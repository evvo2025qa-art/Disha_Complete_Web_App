package pageObject;

import java.util.Iterator;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import StepDefinition.Base;
import io.cucumber.java.it.Data;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class Datajob_pom extends Base{
	public Datajob_pom(){
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//span[contains(text(),'Data Job')]")
	private WebElement btnDatajob;
	@FindBy(xpath = "(//h5[contains(text(),'Data Job')])[1]")
	private WebElement headerDatajob;
	@FindBy(xpath = "//input[@name='searchindatajob']")
	private WebElement searchBtn;
	@FindBy(xpath = "//i[@class='icon-search']")
	private WebElement btnSearch;
	
	//Headers
	@FindBy(xpath = "//thead[@class='thead-light']//tr//th")
	private List<WebElement> DataJobHeader;
	
	@FindBy(xpath = "//tbody[@class='list']//tr//td")
	private List<WebElement> DataJobList;
	
	
	@FindBy(xpath = "//div[@class='pagination justify-content-end mb-0']//a")
	private List<WebElement>PaginationDataJob;
	
	//Pagination Last button
	@FindBy(xpath = "//a[contains(text(),'Last')]")
	private WebElement btnlastPage;
	
	//paginaion Next button
	@FindBy(xpath = "//a[contains(text(),'Next')]")
	private WebElement btnNext;
	
	@FindBy(xpath = "//div[@class='pagination justify-content-end mb-0']")
	private List<WebElement> allPages;
	
	//To find the end page Number -- using the preceding sibling
	@FindBy(xpath = "//div[@class='pagination justify-content-end mb-0']//a[contains(text(),'Next')]/preceding-sibling::a[1]")
	private WebElement endPageCount;
	
//	---------------------------------------------------------------------------------
	//Eye Icon for the for the Data job List
	
	@FindBy(xpath = "//i[@class='icon-eye']")
	private List<WebElement> eyeIconDataJobList;
	
	//Form type
		@FindBy(xpath = "//h5[@id='forms-form_type']")
		private WebElement formType;
	
	//Headers of Audit Details 
	@FindBy(xpath = "//div[@id='nav-tab']//button[contains(text(),'Audit Details')]")
	private WebElement headerAuditDetails;
	
	//Header -Details of STI
	@FindBy(xpath = "//div[contains(text(),'Details of STI')]")
	private WebElement headerDetailsOfSTI;
	
	@FindBy(xpath = "(//div[@class='taskGroupWrap']//div[@class='taskGroupBg bgDarkGrey'])[1]")
	private WebElement valueDetailsOfSTI;
	
	//Header - Visiting Details
	@FindBy(xpath = "//div[@id='la']//div[contains(text(),'Visiting Details')]")
	private WebElement headerVisitingDetails;
	
	@FindBy(xpath = "(//div[@class='taskGroupWrap mt-3 pt-1']//table[@class='table'])[2]")
	private WebElement valueVisitingDetails;
	
	//Header - 
	@FindBy(xpath = "//div[@id='la']//div[contains(text(),'Follow upon Latest Visit')]")
	private WebElement headerLatestvisit;
	
	
	
	
	public void btnclick() {
		launchTime();
		btnDatajob.click();
	}
	
	public void djHeaders() {
		launchTime();
		String textheaderDatajob = headerDatajob.getText();
		System.out.println("Current Module Name : "+textheaderDatajob);
	}
	
	public void datajob() {
		launchTime();
		pagination();
//		datajobHeaders();
		NaviagtePagination();
	}
	
	//to get teh total count of page and get the Last page count
	public void pagination(){
		
		
		for (int i=0; i<allPages.size(); i++) {
			System.out.println(allPages.get(i).getText());
		}
		
		String textendPageCount = endPageCount.getText();
		System.out.println("Total Data available pages : "+textendPageCount);
	}
	
	public void datajobHeaders() {
		int sizeDataJobHeader = DataJobHeader.size();
		System.out.println("-".repeat(140));
		for(int i=0; i<sizeDataJobHeader; i++) {
			System.out.printf("%-20s",DataJobHeader.get(i).getText());		
		}
		System.out.println();
		System.out.println("-".repeat(140));
	}
	public void NaviagtePagination() {
		
		datajobHeaders();
		nextPageDetails();
		int textendPageCount;
		 textendPageCount =Integer.parseInt(endPageCount.getText()) ;
		System.out.println(textendPageCount);
		launchTime();
		for (int i=0; i<=textendPageCount; i++) {
			
	if(btnNext.isEnabled()) {
		btnNext.click();
		
		nextPageDetails();
		
//		textendPageCount++;
//		if(textendPageCount==textendPageCount) {
//			break;	
		}
		System.out.println();
	}
	}
	
	public void nextPageDetails() {
		int sizeDataJobList = DataJobList.size();
		int sizeDataJobHeader = DataJobHeader.size();
		int column[]= new int[sizeDataJobList];
		for (int i=0; i<sizeDataJobList; i++) {
			column[i]=40;
		}
		
		System.out.println(" ".repeat(50));
		for(int i=0; i<sizeDataJobList; i++) {
			System.out.printf("%-"+column[i%sizeDataJobHeader]+"s",DataJobList.get(i).getText());
		
		if((i+1)%sizeDataJobHeader==0) {
			System.out.println();
		}
		}System.out.println();
	}
	
	public void eyeIcon() {
		
	}

}
