package org.okcoder.mybatis.generator.extend;

import java.util.List;

import org.mybatis.generator.api.GeneratedJavaFile;
import org.mybatis.generator.codegen.AbstractJavaClientGenerator;
import org.mybatis.generator.codegen.mybatis3.IntrospectedTableMyBatis3Impl;
import org.mybatis.generator.codegen.mybatis3.javamapper.JavaMapperGenerator;
import org.okcoder.mybatis.generator.extend.javamapper.ExtendedJavaMapperGenerator;

public class MyIntrospectedTableMyBatis3Impl extends IntrospectedTableMyBatis3Impl {

	@Override
	public List<GeneratedJavaFile> getGeneratedJavaFiles() {
		return super.getGeneratedJavaFiles();
	}

	@Override
	protected AbstractJavaClientGenerator createJavaClientGenerator() {
		AbstractJavaClientGenerator answer = super.createJavaClientGenerator();
		if (answer instanceof JavaMapperGenerator) {
			return new ExtendedJavaMapperGenerator();
		}
		return answer;
	}

}
