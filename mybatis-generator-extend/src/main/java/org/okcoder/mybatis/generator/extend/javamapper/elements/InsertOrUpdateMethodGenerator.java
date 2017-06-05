package org.okcoder.mybatis.generator.extend.javamapper.elements;

import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.codegen.mybatis3.javamapper.elements.InsertMethodGenerator;

/**
 * 
 * base on InsertMethod,rename the method name to insertOrUpdate
 *
 */
public class InsertOrUpdateMethodGenerator extends InsertMethodGenerator {

	public InsertOrUpdateMethodGenerator() {
		super(true);
	}

	@Override
	public void addInterfaceElements(Interface interfaze) {
		int size = interfaze.getMethods().size();
		super.addInterfaceElements(interfaze);
		interfaze.getMethods().get(size).setName("insertOrUpdate");
	}

}
