package customBeans;

import hibernateBeans.WarrantsBean;

public class CustomWarrantsCountBean extends WarrantsBean {
	
	private int COUNT_HIA;
	private int COUNT_HI1;
	
	public int getCOUNT_HIA(){
		return COUNT_HIA;
	}
	
	public void setCOUNT_HIA(int cOUNT_HIA){
		COUNT_HIA = cOUNT_HIA;
	}
	
	public int getCOUNT_HI1(){
		return COUNT_HI1;
	}
	
	public void setCOUNT_HI1(int cOUNT_HI1){
		COUNT_HI1 = cOUNT_HI1;
	}

}
