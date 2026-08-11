package dars.sigma.generic.factories;

import dars.sigma.generic.impl.ExcelInputCellImpl;
import dars.sigma.generic.impl.ExcelInputIpImpl;
import dars.sigma.generic.interfaces.ExcelRequestInterface;

public class ExcelRequestFactory {
	
	public static final int PHONE = 1;
	public static final int MSISDN = 2;
	public static final int IMSI = 3;
	public static final int IMEI = 4;
	public static final int ICC = 5;
	public static final int DNI = 6;
	public static final int CIF = 7;
	public static final int PASSPORT = 8;
	public static final int NIE = 9;
	public static final int NAME = 10;
	public static final int INSTALL_ADDRESS = 11;
	public static final int CAB_SUPPORT = 12;
	public static final int BILL_ADDRESS = 13;
	public static final int CELL_ID = 14;
	public static final int COORDINATES= 15;
	public static final int SERIAL_NUMBER = 16;
	public static final int IP = 17;
	public static final int IP_PORT = 18;
	public static final int MAC = 19;
	public static final int EMAIL = 20;
	public static final int CREDIT_CARD = 21;
	public static final int BANK_ACCOUNT = 22;
	public static final int NOT_STRUCTURED = 99;
	
	
	public ExcelRequestInterface getMgr(int inputTypeId) {
		switch(inputTypeId) {
			case CELL_ID: {
				return new ExcelInputCellImpl();
			}
			case IP: {
				return new ExcelInputIpImpl();
			}
			default: {
				return null;
			}
		}
	}
}
