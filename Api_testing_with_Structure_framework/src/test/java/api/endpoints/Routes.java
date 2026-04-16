package api.endpoints;

public class Routes {

	public static String baseurl = "https://api-qa-yuj.excellonconnect.com/v3.0/";

	public static String Str_posturl = baseurl + "StockTransferRequisition/Create";
	public static String Str_update = baseurl + "StockTransferRequisition/{id}/Update";
	public static String Str_pagging = baseurl + "StockTransferRequisition/Paging";
	public static String Department_list = baseurl + "Department/List";
	public static String UOM_List = baseurl + "UnitOfMeasurement/Listt";
	public static String OrgCompanyBranchList_source = baseurl + "Organization/CompanyBranchList";
	public static String OrgCompanyBranchList_destination= baseurl + "Organization/CompanyBranchList";
	
}
