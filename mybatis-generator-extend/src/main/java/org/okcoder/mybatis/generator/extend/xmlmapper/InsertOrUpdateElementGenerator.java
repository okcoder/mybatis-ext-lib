package org.okcoder.mybatis.generator.extend.xmlmapper;

import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.xml.Attribute;
import org.mybatis.generator.api.dom.xml.TextElement;
import org.mybatis.generator.api.dom.xml.XmlElement;
import org.mybatis.generator.codegen.mybatis3.MyBatis3FormattingUtilities;
import org.mybatis.generator.codegen.mybatis3.xmlmapper.elements.AbstractXmlElementGenerator;
import org.mybatis.generator.codegen.mybatis3.xmlmapper.elements.InsertElementGenerator;
import org.mybatis.generator.codegen.mybatis3.xmlmapper.elements.UpdateByPrimaryKeyWithoutBLOBsElementGenerator;

public class InsertOrUpdateElementGenerator extends AbstractXmlElementGenerator {

	void initGenerator(AbstractXmlElementGenerator xeg) {
		xeg.setContext(context);
		xeg.setIntrospectedTable(introspectedTable);
		xeg.setProgressCallback(progressCallback);
		xeg.setWarnings(warnings);
	}

	@Override
	public void addElements(XmlElement parentElement) {

		XmlElement answer = new XmlElement("insert"); //$NON-NLS-1$
		answer.addAttribute(new Attribute("id", "insertOrUpdate")); //$NON-NLS-1$

		FullyQualifiedJavaType parameterType = introspectedTable.getRules().calculateAllFieldsClass();
		answer.addAttribute(new Attribute("parameterType", parameterType.getFullyQualifiedName()));//$NON-NLS-1$

		addSelectKeyElement(answer);

		addInsertElement(answer);
		addUpdateElement(answer);

		parentElement.addElement(answer);
	}

	private void addUpdateElement(XmlElement answer) {
		XmlElement temp = new XmlElement("temp");

		UpdateByPrimaryKeyWithoutBLOBsElementGenerator updateGenerator = new UpdateByPrimaryKeyWithoutBLOBsElementGenerator(
				false);
		initGenerator(updateGenerator);
		updateGenerator.addElements(temp);

		XmlElement updateElement = (XmlElement) temp.getElements().get(0);
		updateElement.setName("if");
		updateElement.getAttributes().clear();
		updateElement.addAttribute(new Attribute("test", "currendRecordCount > 0"));
		answer.addElement(updateElement);
	}

	private void addInsertElement(XmlElement answer) {
		XmlElement temp = new XmlElement("temp");
		InsertElementGenerator insertGenerator = new InsertElementGenerator(false);
		initGenerator(insertGenerator);
		insertGenerator.addElements(temp);

		XmlElement insertElement = (XmlElement) temp.getElements().get(0);
		insertElement.setName("if");
		insertElement.getAttributes().clear();
		insertElement.addAttribute(new Attribute("test", "currendRecordCount == 0"));
		answer.addElement(insertElement);
	}

	private void addSelectKeyElement(XmlElement answer) {
		XmlElement selectKey = new XmlElement("selectKey");
		selectKey.addAttribute(new Attribute("keyProperty", "currendRecordCount"));
		selectKey.addAttribute(new Attribute("resultType", "int"));
		selectKey.addAttribute(new Attribute("order", "BEFORE"));

		StringBuilder sb = new StringBuilder();
		sb.append("select COUNT(*) from "); //$NON-NLS-1$
		sb.append(introspectedTable.getFullyQualifiedTableNameAtRuntime());

		boolean and = false;
		for (IntrospectedColumn introspectedColumn : introspectedTable.getPrimaryKeyColumns()) {
			if (and) {
				sb.append(" and "); //$NON-NLS-1$
			} else {
				sb.append(" where "); //$NON-NLS-1$
				and = true;
			}

			sb.append(MyBatis3FormattingUtilities.getAliasedEscapedColumnName(introspectedColumn));
			sb.append(" = "); //$NON-NLS-1$
			sb.append(MyBatis3FormattingUtilities.getParameterClause(introspectedColumn));
		}
		selectKey.addElement(new TextElement(sb.toString()));

		answer.addElement(selectKey);
	}

}
