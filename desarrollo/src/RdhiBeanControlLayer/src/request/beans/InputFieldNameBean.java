package request.beans;

import java.io.Serializable;

public class InputFieldNameBean implements Serializable{
	private String salutation;
	private String name;
	private String middleName;
	private String surname;
	private String surnamePrefix;
	private String surnameSuffix;
	private String secondSurname;
	private String secondSurnamePrefix;
	private String secondSurnameSuffix;
	
	public InputFieldNameBean() {
		super();
	}

	public InputFieldNameBean(String salutation, String name,
			String middleName, String surname, String surnamePrefix,
			String surnameSuffix, String secondSurname,
			String secondSurnamePrefix, String secondSurnameSuffix) {
		super();
		this.salutation = salutation;
		this.name = name;
		this.middleName = middleName;
		this.surname = surname;
		this.surnamePrefix = surnamePrefix;
		this.surnameSuffix = surnameSuffix;
		this.secondSurname = secondSurname;
		this.secondSurnamePrefix = secondSurnamePrefix;
		this.secondSurnameSuffix = secondSurnameSuffix;
	}

	public String getSalutation() {
		return salutation;
	}

	public void setSalutation(String salutation) {
		this.salutation = salutation;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getSurnamePrefix() {
		return surnamePrefix;
	}

	public void setSurnamePrefix(String surnamePrefix) {
		this.surnamePrefix = surnamePrefix;
	}

	public String getSurnameSuffix() {
		return surnameSuffix;
	}

	public void setSurnameSuffix(String surnameSuffix) {
		this.surnameSuffix = surnameSuffix;
	}

	public String getSecondSurname() {
		return secondSurname;
	}

	public void setSecondSurname(String secondSurname) {
		this.secondSurname = secondSurname;
	}

	public String getSecondSurnamePrefix() {
		return secondSurnamePrefix;
	}

	public void setSecondSurnamePrefix(String secondSurnamePrefix) {
		this.secondSurnamePrefix = secondSurnamePrefix;
	}

	public String getSecondSurnameSuffix() {
		return secondSurnameSuffix;
	}

	public void setSecondSurnameSuffix(String secondSurnameSuffix) {
		this.secondSurnameSuffix = secondSurnameSuffix;
	}
	
}
