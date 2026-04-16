package api.payload;

import java.util.List;

// ==========================
// MAIN CLASS
// ==========================
public class User {
	private String sourceOrganizationId;
	private String sourceOrganizationName;
	private String sourceParentOrganizationId;
	private String sourceParentOrganizationName;
	private String status;
	private String docDate;
	private String destinationOrganizationId;
	private String destinationWarehouseId;
	private String destinationWarehouseName;
	private String destinationOrganizationName;
	private String destinationParentOrganizationId;
	private String destinationParentOrganizationName;
	private String tabs;
	private String documentNumber;
	private String systemName;
	private String documentTypeName;

	// _params fields (flattened)
	private String module;
	private String type;
	private String page;

	private String inventoryTypeName;
	private Integer natureOfTransactionEnum;
	private String channelId;
	private String organizationId;
	private String parentOrganizationId;
	private String inventoryCreatedBy;
	private String createdByName;
	private Integer totalQuantity;

	// Nested SavedPriceWithTax related fields (if flattened)
	private Double unitPrice;
	private Double minPrice;
	private Double maxPrice;
	private Boolean isRateEditable;
	private Boolean isTaxIncluded;
	private Double totalDiscount;
	private String message;

	// ChargeAuthorities fields
	private String chargeType;
	private Double chargeRate;
	private Double chargeAmount;

	// Taxes fields
	private String taxComponentName;
	private Double taxComponentPercentage;
	private Double taxComponentAmount;

	// ProductDetails (flattened - first level only)
	private List<Object> productDetails;
	// Root fields
	private String sourceWarehouseId;

	public List<Object> getProductDetails() {
		return productDetails;
	}

	public void setProductDetails(List<Object> productDetails) {
		this.productDetails = productDetails;
	}

	public String getSourceWarehouseId() {
		return sourceWarehouseId;
	}

	public void setSourceWarehouseId(String sourceWarehouseId) {
		this.sourceWarehouseId = sourceWarehouseId;
	}

	public String getSourceOrganizationId() {
		return sourceOrganizationId;
	}

	public void setSourceOrganizationId(String sourceOrganizationId) {
		this.sourceOrganizationId = sourceOrganizationId;
	}

	public String getSourceOrganizationName() {
		return sourceOrganizationName;
	}

	public void setSourceOrganizationName(String sourceOrganizationName) {
		this.sourceOrganizationName = sourceOrganizationName;
	}

	public String getSourceParentOrganizationId() {
		return sourceParentOrganizationId;
	}

	public void setSourceParentOrganizationId(String sourceParentOrganizationId) {
		this.sourceParentOrganizationId = sourceParentOrganizationId;
	}

	public String getSourceParentOrganizationName() {
		return sourceParentOrganizationName;
	}

	public void setSourceParentOrganizationName(String sourceParentOrganizationName) {
		this.sourceParentOrganizationName = sourceParentOrganizationName;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDocDate() {
		return docDate;
	}

	public void setDocDate(String docDate) {
		this.docDate = docDate;
	}

	public String getDestinationOrganizationId() {
		return destinationOrganizationId;
	}

	public void setDestinationOrganizationId(String destinationOrganizationId) {
		this.destinationOrganizationId = destinationOrganizationId;
	}

	public String getDestinationWarehouseId() {
		return destinationWarehouseId;
	}

	public void setDestinationWarehouseId(String destinationWarehouseId) {
		this.destinationWarehouseId = destinationWarehouseId;
	}

	public String getDestinationWarehouseName() {
		return destinationWarehouseName;
	}

	public void setDestinationWarehouseName(String destinationWarehouseName) {
		this.destinationWarehouseName = destinationWarehouseName;
	}

	public String getDestinationOrganizationName() {
		return destinationOrganizationName;
	}

	public void setDestinationOrganizationName(String destinationOrganizationName) {
		this.destinationOrganizationName = destinationOrganizationName;
	}

	public String getDestinationParentOrganizationId() {
		return destinationParentOrganizationId;
	}

	public void setDestinationParentOrganizationId(String destinationParentOrganizationId) {
		this.destinationParentOrganizationId = destinationParentOrganizationId;
	}

	public String getDestinationParentOrganizationName() {
		return destinationParentOrganizationName;
	}

	public void setDestinationParentOrganizationName(String destinationParentOrganizationName) {
		this.destinationParentOrganizationName = destinationParentOrganizationName;
	}

	public String getTabs() {
		return tabs;
	}

	public void setTabs(String tabs) {
		this.tabs = tabs;
	}

	public String getDocumentNumber() {
		return documentNumber;
	}

	public void setDocumentNumber(String documentNumber) {
		this.documentNumber = documentNumber;
	}

	public String getSystemName() {
		return systemName;
	}

	public void setSystemName(String systemName) {
		this.systemName = systemName;
	}

	public String getDocumentTypeName() {
		return documentTypeName;
	}

	public void setDocumentTypeName(String documentTypeName) {
		this.documentTypeName = documentTypeName;
	}

	public String getModule() {
		return module;
	}

	public void setModule(String module) {
		this.module = module;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getPage() {
		return page;
	}

	public void setPage(String page) {
		this.page = page;
	}

	public String getInventoryTypeName() {
		return inventoryTypeName;
	}

	public void setInventoryTypeName(String inventoryTypeName) {
		this.inventoryTypeName = inventoryTypeName;
	}

	public Integer getNatureOfTransactionEnum() {
		return natureOfTransactionEnum;
	}

	public void setNatureOfTransactionEnum(Integer natureOfTransactionEnum) {
		this.natureOfTransactionEnum = natureOfTransactionEnum;
	}

	public String getChannelId() {
		return channelId;
	}

	public void setChannelId(String channelId) {
		this.channelId = channelId;
	}

	public String getOrganizationId() {
		return organizationId;
	}

	public void setOrganizationId(String organizationId) {
		this.organizationId = organizationId;
	}

	public String getParentOrganizationId() {
		return parentOrganizationId;
	}

	public void setParentOrganizationId(String parentOrganizationId) {
		this.parentOrganizationId = parentOrganizationId;
	}

	public String getInventoryCreatedBy() {
		return inventoryCreatedBy;
	}

	public void setInventoryCreatedBy(String inventoryCreatedBy) {
		this.inventoryCreatedBy = inventoryCreatedBy;
	}

	public String getCreatedByName() {
		return createdByName;
	}

	public void setCreatedByName(String createdByName) {
		this.createdByName = createdByName;
	}

	public Integer getTotalQuantity() {
		return totalQuantity;
	}

	public void setTotalQuantity(Integer totalQuantity) {
		this.totalQuantity = totalQuantity;
	}

	public Double getUnitPrice() {
		return unitPrice;
	}

	public void setUnitPrice(Double unitPrice) {
		this.unitPrice = unitPrice;
	}

	public Double getMinPrice() {
		return minPrice;
	}

	public void setMinPrice(Double minPrice) {
		this.minPrice = minPrice;
	}

	public Double getMaxPrice() {
		return maxPrice;
	}

	public void setMaxPrice(Double maxPrice) {
		this.maxPrice = maxPrice;
	}

	public Boolean getIsRateEditable() {
		return isRateEditable;
	}

	public void setIsRateEditable(Boolean isRateEditable) {
		this.isRateEditable = isRateEditable;
	}

	public Boolean getIsTaxIncluded() {
		return isTaxIncluded;
	}

	public void setIsTaxIncluded(Boolean isTaxIncluded) {
		this.isTaxIncluded = isTaxIncluded;
	}

	public Double getTotalDiscount() {
		return totalDiscount;
	}

	public void setTotalDiscount(Double totalDiscount) {
		this.totalDiscount = totalDiscount;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getChargeType() {
		return chargeType;
	}

	public void setChargeType(String chargeType) {
		this.chargeType = chargeType;
	}

	public Double getChargeRate() {
		return chargeRate;
	}

	public void setChargeRate(Double chargeRate) {
		this.chargeRate = chargeRate;
	}

	public Double getChargeAmount() {
		return chargeAmount;
	}

	public void setChargeAmount(Double chargeAmount) {
		this.chargeAmount = chargeAmount;
	}

	public String getTaxComponentName() {
		return taxComponentName;
	}

	public void setTaxComponentName(String taxComponentName) {
		this.taxComponentName = taxComponentName;
	}

	public Double getTaxComponentPercentage() {
		return taxComponentPercentage;
	}

	public void setTaxComponentPercentage(Double taxComponentPercentage) {
		this.taxComponentPercentage = taxComponentPercentage;
	}

	public Double getTaxComponentAmount() {
		return taxComponentAmount;
	}

	public void setTaxComponentAmount(Double taxComponentAmount) {
		this.taxComponentAmount = taxComponentAmount;
	}

}
