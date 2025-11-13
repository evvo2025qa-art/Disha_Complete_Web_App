package pageObject;

import java.util.List;
import java.util.Random;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import StepDefinition.Base;

public class ATP_pom extends Base{
	
	int a;
	
	int b;
	
	
	
	
	
	
	public ATP_pom(){
		PageFactory.initElements(driver,this);
		
	}
	@FindBy(xpath = "//span[contains(text(),'ATP')]")
	private WebElement btnATP;
	@FindBy(xpath = "//div[@class='pageTitleWrap pb-0']")
	private WebElement ATPheaders;
	@FindBy(xpath = "//div[@id='nav-tab']/button")
	private List<WebElement> allSections;
	@FindBy(xpath = "//button[contains(normalize-space(text()),'ATP History')]")
	private WebElement atpHistory;
	@FindBy(xpath = "//button[contains(normalize-space(text()),'ATP Tickets')]")
	private WebElement atpTickets;
	@FindBy(xpath = "//button[contains(normalize-space(text()),'24 Hour Request')]  ")
	private WebElement hrsRequest;
	
	//Header
	@FindBy(xpath = "//h5[contains(normalize-space(text()),'ATP List')]")
	private WebElement HeaderATP;
	//Headers of ATP List
	
	@FindBy(xpath = "(//thead[@class='thead-light'])[1]//tr//th")
	private List<WebElement> headerList;
	
	@FindBy(xpath = "(//tbody[@class='list'])[1]//tr//td")
	private List<WebElement> ATPList;
	
	//Eye icon 
	@FindBy(xpath = "//tr//td//div//a//i[@class='icon-eye']")
	private List<WebElement> eyeIconATP;
	
	//Inside user Details on ATP after clicking the eye icon
	
	@FindBy(xpath = "//div[@class='taskGroup']")
	private List<WebElement> userDetails;
	
	@FindBy(xpath = "//thead[@class='thead-light']//tr//th")
	private List<WebElement> detailedATPHeader;
	
	@FindBy(xpath = "//tbody[@class='list']//tr//td")
	private List<WebElement> userDetailedATP;
	
	
	//More option [Edit, Approve]
	@FindBy(xpath = "//i[@class='fas fa-ellipsis-v']")
//	private List<WebElement> editIcon;
	private WebElement editIcon;
	
	
	@FindBy(xpath = "//a[contains(text(),'Edit')]")
//	private List<WebElement> btnEdit;
	private WebElement btnEdit;
	
	//Remarks field
	@FindBy(xpath = "//input[@name='remarks']")
	private WebElement remarksField;
	
	@FindBy(xpath = "//button[contains(text(),'Save')]")
	private WebElement btnSave;
	
	//Success Text  and Navigate back normally
	@FindBy(xpath = "//h4[contains(text(),'Success')]")
	private WebElement textSuccess;
	
	@FindBy(xpath = "//button[(@class='btn btn-primary btn-sm')and (contains(text(),'Ok'))]")
	private WebElement btnOk;
	
	//text Approved
	@FindBy(xpath = "//div[@class='dropdown-menu dropdown-menu-right dropdown-menu-arrow show']//a[contains(normalize-space(text()),'Approve')]")
	private WebElement menuApprove;
	
	@FindBy(xpath = "//span[contains(normalize-space(text()),'Approved')]")
	private WebElement txtApproved;
	
	//text pending
	@FindBy(xpath = "//span[contains(normalize-space(text()),'Pending')]")
	private WebElement txtPending;
	
	//text Incomplete
	@FindBy(xpath = "//span[contains(normalize-space(text()),'In-Complete')]")
	private WebElement txtIncomplete;
	
	//text Change-Suggest
	
	@FindBy(xpath = "//div[@class='dropdown-menu dropdown-menu-right dropdown-menu-arrow show']//a[contains(text(),'Change Suggest')]")
	private WebElement menuChangeSuggest;
	
	@FindBy(xpath = "//td//span[contains(normalize-space(text()),'Change-Suggested')]")
	private List<WebElement> statusChangeSuggest;
	
	@FindBy(xpath = "//td//span[contains(normalize-space(text()),'Change-Suggested')]")
	private WebElement statusChangeSuggest1;
	
	@FindBy(xpath = "//a[contains(text(),'Change Suggest')]")
	private WebElement txtChangeSuggest;
	
//	@FindBy(xpath = "//span[contains(text(),'Change-Suggested')]")
//	private WebElement status
			
	
	@FindBy(xpath = "//textarea[@class='form-control' and @id='changesNeedDescription']")
	private WebElement txtBoxChangeSuggest;
	
	//submit button for change suggest
	@FindBy(xpath = "//button[contains(text(),'Submit') and @id='submitChangesNeed']")
	private WebElement btnSubmitChangeSuggest;
	
	
	
	
	//row and column value 
	
	@FindBy(xpath = "table[@class='table align-items-center table-flush']//tr")
	private List<WebElement> rows;
	
	@FindBy(xpath = "table[@class='table align-items-center table-flush']//th")
	private List<WebElement> columns;
	
	@FindBy(xpath = "//*[@id=\"panel\"]/div[2]/div[2]/div[2]/table/tbody/tr[(i+1)+]/td[13]/span")
	private WebElement col;
	
	
	private void rand() {
	
//		Random random = new Random(222255);
//		a= random.nextInt();
//		b = random.nextInt();
//		System.out.println(a);
//		//to find the column value
		
		//table[@class='table align-items-center table-flush']//th---------> column
		//table[@class='table align-items-center table-flush']//tr---------> row
		
	for (int i=0; i<rows.size();i++) {
		for (int j=0; j<=columns.size(); j++) {
			String textcol = col.getText();
//			if(textcol.equals("Pending")) {
				System.out.println(textcol);
			}
			
		}
	}
		
	
	
	
	
	private void printStatement() {
		
		int []column= new int[] {10,10,10,10,10,15,15,15,15,15,10,10,10,10};
		int sizeheaderList = headerList.size();
		for (int i=0; i<sizeheaderList;i++) {
			System.out.println(headerList.get(i).getText());
			
		}System.out.println();
//		for (int width : column) {
//			System.out.print("-".repeat(width));
//		}
		System.out.println();
		for(int j=0; j<ATPList.size();j++) {
			System.out.println(ATPList.get(j).getText());
		}
	}
	
	private void EditAndComplete()  {
		
		
		
		int sizeeyeIconATP = eyeIconATP.size();
		for (int i=0; i<sizeeyeIconATP; i++) {
			eyeIconATP.get(i).click();
		
			launchTime();
		int sizeuserDetails = userDetails.size();
		for (int j=0; j<sizeuserDetails; j++) {
			System.out.println(userDetails.get(j).getText());
				
		}
	
		}
		
	}
			
//		if(txtPending.getText().equals("Pending")) {
//			if(statusChangeSuggest1.getText().equals("Change-Suggested")) {
//			editIcon.click();
////			btnEdit.click();
//			menuChangeSuggest.click();
//			txtBoxChangeSuggest.click();
//			txtBoxChangeSuggest.sendKeys(" RanGen "+a);
//			btnSubmitChangeSuggest.click();
//			String texttextSuccess = textSuccess.getText();
//			System.out.println("Remarks of Change suggestion"+texttextSuccess);
//			btnOk.click();
//			
//			
////			remarksField.click();
////			remarksField.sendKeys(" randomGen "+a);
////			btnSave.click();
////			btnOk.click();
//			launchTime();
////			driver.navigate().back();
////			driver.navigate().back();
//			for(int k=0; k<ATPList.size();k++) {
//				System.out.println(ATPList.get(k).getText());
//			}driver.navigate().back();
//		}
//		
//		else if (txtApproved.getText().equals("Approved")){
//			for(int k=0; k<ATPList.size();k++) {
//				System.out.println(ATPList.get(k).getText());
//			}
//		}
//		
//		}
//		
//		else if(statusChangeSuggest1.getText().equals("Change-Suggested")){
//			for (int a=0; a<statusChangeSuggest.size(); a++) {
//				
//			editIcon.click();
//			btnEdit.click();
//			launchTime();
//			remarksField.click();
//			remarksField.sendKeys(" randomGen "+a);
//			btnSave.click();
//			btnOk.click();
//			launchTime();
//			driver.navigate().back();
//			driver.navigate().back();
//			for(int k=0; k<ATPList.size();k++) {
//				System.out.println(ATPList.get(k).getText());
//			}driver.navigate().back();
//			}
//		}
//		else if(txtIncomplete.getText().equals("In-Complete")) {
//			for(int k=0; k<ATPList.size();k++) {
//				System.out.println(ATPList.get(k).getText());
//			}
//		}
//		}
//		}
//		
//		
//	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void btnATP() {
		btnATP.click();
	}
	public void ATPheaders() {
		String textATPheaders = ATPheaders.getText();
		System.out.println(textATPheaders);
		
	}
	public void allHeader() {
		int a=1;
//		int k;
		int sizeallSections = allSections.size();
//		for ( k=0; k<=3; k++) {
//			System.out.println(k);
//		}
		
		System.out.println("Sections Preseted in the ATP module");
		for (int i=0; i<sizeallSections; i++) {
			
			System.out.println(i+1+" "+allSections.get(i).getText()); 
		}
		
	}
//	public void atpHistory() {
//
//		int sizeheaderList = headerList.size();
//		String[] TotalHeader = new String [sizeheaderList];
//		for (int i=0; i<sizeheaderList; i++) {
//			TotalHeader[i] = headerList.get(i).getText();
//		}
//		System.out.println("Total Count of Headers"+TotalHeader.length );
//		for (String headersCount: TotalHeader) {
//			System.out.println(headersCount);
//		}
//		int[] column = new int [TotalHeader.length];
//		int value =12;
//		for (int i=0;i<column.length;i++) {
//			column[i]=value;
//			value +=5;
//		}for (int i=0; i<column.length; i++) {
//			System.out.printf("%-"+column[i]+"s",headerList.get(i).getText());
//		}System.out.println();
//		for (int width: column) {
//			System.out.print("-".repeat(width));
//		}
//		System.out.println();
//		for(int j=0; j<ATPList.size(); j++) {
//			System.out.printf("%-"+column[j%column.length]+"s",ATPList.get(j).getText());
//			
//			if((j+1)%column.length==0) {
//				System.out.println();
//			}
//		}
//	}
	
	public void atpHistory1() {
		
		int[] column = new int [] {10, 23,25 , 30, 30, 10};
		System.out.println();
		int sizeheaderList = headerList.size();
		for (int i=0; i<sizeheaderList; i++) {
			System.out.printf("%-"+column[i]+"s",headerList.get(i).getText());
		}System.out.println();
		for (int width: column) {
			System.out.print("-".repeat(width));
		}System.out.println();
		for (int j=0; j<ATPList.size(); j++) {
			System.out.printf("%-"+column[j%sizeheaderList]+"s",ATPList.get(j).getText());
			if ((j+1)%sizeheaderList==0) {
			System.out.println();
			}
		}
		EditAndComplete();
		rand();
	}


}
