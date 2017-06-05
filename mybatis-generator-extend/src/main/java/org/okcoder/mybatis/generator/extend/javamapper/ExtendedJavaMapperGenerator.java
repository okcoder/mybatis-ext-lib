package org.okcoder.mybatis.generator.extend.javamapper;

import java.util.List;

import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.codegen.AbstractXmlGenerator;
import org.mybatis.generator.codegen.mybatis3.javamapper.JavaMapperGenerator;
import org.mybatis.generator.codegen.mybatis3.javamapper.elements.AbstractJavaMapperMethodGenerator;
import org.mybatis.generator.codegen.mybatis3.javamapper.elements.SelectByPrimaryKeyMethodGenerator;
import org.okcoder.mybatis.generator.extend.javamapper.elements.InsertOrUpdateMethodGenerator;
import org.okcoder.mybatis.generator.extend.xmlmapper.ExtendedXMLGenerator;

public class ExtendedJavaMapperGenerator extends JavaMapperGenerator {

	@Override
	protected void addSelectByPrimaryKeyMethod(Interface interfaze) {
		if (introspectedTable.getRules().generateSelectByPrimaryKey()) {
			AbstractJavaMapperMethodGenerator methodGenerator = new SelectByPrimaryKeyMethodGenerator(true);
			initializeAndExecuteGenerator(methodGenerator, interfaze);
		}
	}

	/**
	 * add InsertOrUpdateMethodGenerator
	 */
	@Override
	public List<CompilationUnit> getCompilationUnits() {
		List<CompilationUnit> answer = super.getCompilationUnits();
		Interface interfaze = (Interface) answer.stream().filter(cu -> cu instanceof Interface).findFirst().get();
		addInsertOrUpdateMethod(interfaze);
		return answer;
	}

	protected void addInsertOrUpdateMethod(Interface interfaze) {
		AbstractJavaMapperMethodGenerator methodGenerator = new InsertOrUpdateMethodGenerator();
		initializeAndExecuteGenerator(methodGenerator, interfaze);
	}

	@Override
	public AbstractXmlGenerator getMatchedXMLGenerator() {
		return new ExtendedXMLGenerator();
	}

}
