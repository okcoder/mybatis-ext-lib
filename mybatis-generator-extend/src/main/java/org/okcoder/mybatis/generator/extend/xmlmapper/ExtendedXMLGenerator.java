package org.okcoder.mybatis.generator.extend.xmlmapper;

import org.mybatis.generator.api.dom.xml.XmlElement;
import org.mybatis.generator.codegen.mybatis3.xmlmapper.XMLMapperGenerator;
import org.mybatis.generator.codegen.mybatis3.xmlmapper.elements.AbstractXmlElementGenerator;
import org.okcoder.mybatis.generator.extend.xmlmapper.InsertOrUpdateElementGenerator;

public class ExtendedXMLGenerator extends XMLMapperGenerator {

	@Override
	protected XmlElement getSqlMapElement() {
		XmlElement answer = super.getSqlMapElement();
		addInsertOrUpdateElement(answer);
		return answer;
	}

	protected void addInsertOrUpdateElement(XmlElement parentElement) {
		AbstractXmlElementGenerator elementGenerator = new InsertOrUpdateElementGenerator();
		initializeAndExecuteGenerator(elementGenerator, parentElement);
	}
}
