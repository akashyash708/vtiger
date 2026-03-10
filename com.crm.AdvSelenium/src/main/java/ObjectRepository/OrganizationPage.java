package ObjectRepository;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {

	@FindBy(xpath = "//img[@title='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name = "accountname")
	private WebElement orgname;
	
	@FindBy(id = "email1")
	private WebElement emailtextbox;
	
	@FindBy(name = "industry")
	private WebElement indstrydrop;
	
	@FindBy(name = "bill_street")
	private WebElement billaddress;
	
	@FindBy(name = "ship_street")
	private WebElement shippingaddress;
	
	@FindBy(id = "bill_city")
	private WebElement billcity;
	
	@FindBy(id = "ship_city")
	private WebElement shippingcity;
	
	@FindBy(id = "bill_state")
	private WebElement billingstate;
	
	@FindBy(id = "ship_state")
	private WebElement shippingstate;
	
	@FindBy(id = "bill_country")
	private WebElement billingcounty;
	
	@FindBy(id = "ship_country")
	private WebElement shippingcountry;
	
	@FindBy(name = "description")
	private WebElement description;
	
	@FindBy(name = "button")
	private WebElement savebutton;
	
	@FindBy(name = "button")
	private WebElement cancelbutton;
	
	
	
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgname() {
		return orgname;
	}

	public WebElement getEmailtextbox() {
		return emailtextbox;
	}

	public WebElement getIndstrydrop() {
		return indstrydrop;
	}

	public WebElement getBilladdress() {
		return billaddress;
	}

	public WebElement getShippingaddress() {
		return shippingaddress;
	}

	public WebElement getBillcity() {
		return billcity;
	}

	public WebElement getShippingcity() {
		return shippingcity;
	}

	public WebElement getBillingstate() {
		return billingstate;
	}

	public WebElement getShippingstate() {
		return shippingstate;
	}

	public WebElement getBillingcounty() {
		return billingcounty;
	}

	public WebElement getShippingcountry() {
		return shippingcountry;
	}

	public WebElement getDescription() {
		return description;
	}

	public WebElement getSavebutton() {
		return savebutton;
	}

	public WebElement getCancelbutton() {
		return cancelbutton;
	}
	
	
	
	
	
}
