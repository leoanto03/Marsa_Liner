<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%> 
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" ng-submit="search(quotation)">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Quotation</label>
								<div class="col-md-7">
									<div id="quotationNo"
										class="selectivity-input example-input selectivity-slot vessel_sel"></div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">

									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="quotation.validFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">SECTOR</label>
								<div class="col-md-7">

									<select id="sector" multiple="multiple" name="sector"
										ng-model="quotation.lsec"
										ng-options="option.id for option in sectorList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in sectorList"
											value="{{getsectorId(option)}}"
											data-ng-bind-template="{{option.sector}}"></option>
									</select>

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<selectivity list="port" property="quotation.pol" id="pol_id"
										object="pol" ng-model="quotation.pol"></selectivity>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="quotation.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

							<div class="form-group form-group-label-left">
								<label class="col-md-5 control-label">POL ISO</label>
								<div class="col-md-7">
									<selectivity list="portISOList" property="quotation.polIso"
										id="poliso" friendly-name="POL ISO"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<selectivity list="port" property="quotation.pod" id="pod_id"
										object="pod" ng-model="quotation.pod"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<selectivity list="customerList"
										property="quotation.customerCode" id="customerCode"
										form-name="phcForCustomerForm" friendly-name="Customer"
										name="customerCode" ng-model="quotation.customerCode"></selectivity>
								</div>
							</div>

							<div class="form-group form-group-label-left">
								<label class="col-md-5 control-label">POD ISO</label>
								<div class="col-md-7">
									<selectivity list="portISOList" property="quotation.podIso"
										id="podiso" friendly-name="POD ISO"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>

				</div>
				<br>
				<div class="row text-center">

					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search">
									<i class="fa fa-search"></i>
								</button>
							</security:authorize>
							<button class="btn btn-info" type="button" tooltip="Reset"
								ng-click="reset()">
								<i class="fa fa-undo"></i>
							</button>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button class="btn btn-primary" type="button" ng-click="add()"
									tooltip="Add">
									<i class="fa fa-plus"></i>
								</button>
							</security:authorize>
							<button class="btn btn-success" type="button"
								ng-click="inActive()">Inactive Quotes</button>

							<%-- <button class="btn btn-success" type="button"
								ng-click="excessBuild()">Excess Invoiced</button>
							<!-- <a id="fMCustomerWiseExcelLink" stype="display:none" href="filePath/PendingExcessInvoice.xlsx" download="PendingExcessInvoice.xlsx"></a> -->
							<button class="btn btn-success" type="button"
								id="fMCustomerWiseExcelLink" ng-click="pendingExcess()">Pending
								Excess Invoice</button>
							<button class="btn btn-success" type="button"
								ng-click="inActive()">Inactive Quotes</button>

							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-success" type="button" id="excel_export"
									ng-click="excelExport()">Excel Export</button>
							</security:authorize> --%>




						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a> Dead Freight Master List</a></li>
			</ol>
		</div>
		<div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="width_1"></th>
							<th class="sorting width_10" st-sort="quotationNo">Provision
								No</th>
							<th class="sorting width_5" st-sort="voyage">DF Type</th>
							<th class="sorting width_10" st-sort="customerCode">Customer</th>
							<th class="sorting width_5" st-sort="sectorName">Sector</th>
							<th class="sorting width_10" st-sort="voyage">Voyage</th>
							<th class="sorting width_5" st-sort="dfTeus">DF Rate</th>

							<th class="sorting width_5" st-sort="dfRate">DF Quantity</th>
							<th class="sorting width_10" st-sort="option">Contract Type</th>
							<!-- <th class="sorting width_10" st-sort="sailingDate">Sailing
								Dt.</th> -->
							<th class="sorting width_10" st-sort="createdDate">Created
								Date</th>
							<!-- <th class="sorting width_10" st-sort="dfInvoiceNo">DF Inv.
								No.</th>
							<th class="sorting width_10" st-sort="excessInvoiceNo">Excess
								Inv. No.</th> -->
							<th class="sorting width_15" st-sort="remarks">Remarks</th>
							<th class="sorting width_10" st-sort="invVoy">Invoiced
								Voyages</th>
							<th class="sorting width_10" st-sort="invNo">Invoice No's</th>
							<!-- <th class="sorting width_10" st-sort="validFrom1">Valid From</th>
							<th class="sorting width_10" st-sort="validTill1">Valid Till</th> -->
							<th class="sorting width_10" st-sort="isDraft">Is Draft</th>
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td class=""><label class="i-checks m-b-none"> <input
									type="checkbox" name="post[]"> <i></i>
							</label></td>
							<td><a
								href="#/deadFreightProvision/view/{{objTranslationItem.quotationNo}}">
									<span tooltip="{{objTranslationItem.quotationNo}}"
									class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
							</a> 
							<i class="fa fa-info-circle text-primary"
								style="cursor: pointer; color: red; margin-left: 10%;"
								ng-click="getInvandVoy(objTranslationItem)"
								data-toggle="tooltip"
								data-original-title="Invoice Generated Voyages" tooltip></i>
								</td>
							<td><span tooltip="{{objTranslationItem.type}}"
								class="tool-tip-span">{{objTranslationItem.type}}</span></td>
							<td><span tooltip="{{objTranslationItem.customerCode}}"
								class="tool-tip-span">{{objTranslationItem.customerCode}}</span>
							</td>
							<td><span tooltip="{{objTranslationItem.sectorName}}"
								class="tool-tip-span">{{objTranslationItem.sectorName}}</span></td>
							<td><span tooltip="{{objTranslationItem.voyage}}"
								class="tool-tip-span">{{objTranslationItem.voyage}}</span></td>
							<td><span tooltip="{{objTranslationItem.dfRate}}"
								class="tool-tip-span">{{objTranslationItem.dfRate}}</span></td>
							<td><span tooltip="{{objTranslationItem.dfTeus}}"
								class="tool-tip-span">{{objTranslationItem.dfTeus}}</span></td>
							<td><span tooltip="{{objTranslationItem.option}}"
								class="tool-tip-span">{{objTranslationItem.option}}</span></td>
							<!-- <td><span tooltip="{{objTranslationItem.sailingDate}}"
								class="tool-tip-span">{{objTranslationItem.sailingDate}}</span></td> -->
							<td><span tooltip="{{objTranslationItem.createdDate}}"
								class="tool-tip-span">{{objTranslationItem.createdDate}}</span></td>
							<!-- <td><a
								href="#/invoice/generalinvoice/view/{{objTranslationItem.dfInvoiceNo}}"
								target="_blank"> <span
									tooltip="{{objTranslationItem.dfInvoiceNo}}"
									class="tool-tip-span font-blue ng-scope ng-binding">{{objTranslationItem.dfInvoiceNo}}</span></a></td>
							<td><a
								href="#/invoice/generalinvoice/view/{{objTranslationItem.excessInvoiceNo}}"
								target="_blank"> <span
									tooltip="{{objTranslationItem.excessInvoiceNo}}"
									class="tool-tip-span font-blue ng-scope ng-binding">{{objTranslationItem.excessInvoiceNo}}</span></a></td> -->
							<td><span tooltip="{{objTranslationItem.remarks}}"
								class="tool-tip-span">{{objTranslationItem.remarks}}</span></td>
							<td><span data-toggle="tooltip" data-original-title="{{objTranslationItem.invoiceVoy}}" tooltip>{{objTranslationItem.invVoy}}</span></td>
							<td><span data-toggle="tooltip" data-original-title="{{objTranslationItem.invoiceNo}}" tooltip>{{objTranslationItem.invNo}}</span></td>


							<!-- <td><span tooltip="{{objTranslationItem.validFrom}}"
								class="tool-tip-span">{{objTranslationItem.validFrom}}</span></td>

							<td><span tooltip="{{objTranslationItem.validTill}}"
								class="tool-tip-span">{{objTranslationItem.validTill}}</span></td> -->
							<td><span tooltip="{{objTranslationItem.isDraft}}"
								class="tool-tip-span">{{objTranslationItem.isDraft}}</span></td>
							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span
										ng-if="(objTranslationItem.dfInvoiceNo=='' || objTranslationItem.dfInvoiceNo==null) && (objTranslationItem.isDraft == 'Draft' || objTranslationItem.isDraft == '')">
										<i class="fa  fa-pencil text-success text"
										data-ng-click="editRowBtn(objTranslationItem.quotationNo)"
										tooltip="Edit"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span
										ng-if="(objTranslationItem.dfInvoiceNo=='' || objTranslationItem.dfInvoiceNo==null) && (objTranslationItem.isDraft == 'Draft' || objTranslationItem.isDraft == '')">
										<i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.quotationNo,$index)"
										tooltip="Delete"></i>
									</span>
								</security:authorize> <span data-toggle="tooltip" title="Save As" class="text-right"
								style="margin-left: 10px;"> <i
									class="fa fa-floppy-o text-info-dker text"
									data-ng-click="copyRow(objTranslationItem.quotationNo)"></i>
							</span> <!-- <span data-toggle="tooltip" title="Save As" class="text-right"
								style="margin-left: 10px;"> <i
									class="fa fa-floppy-o text-info-dker text"
									data-ng-click="copyRow(objTranslationItem.quotationNo)"></i>
									</span> --> <%-- <security:authorize access="hasRole('${form_code}_${approve}')">
							 <span data-toggle="tooltip" title="Hold" class="text-right" ng-if="!objTranslationItem.holdrelease" >
                                        <i  class="fa fa-pause"   style="font-size:12px;color:red"  type="button"  ng-click="holdbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span>
                             <span data-toggle="tooltip" title="Release" class="text-right" ng-if="objTranslationItem.holdrelease">
	                                  	<i  class="fa fa-play" type="button" ng-click="relsbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index)"></i>  </span>
							</security:authorize> --%></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
<script type="text/ng-template" id="popupctrl">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div><h5>Do You Want Hold This Quotataion.....!<h5></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="popupctrcheck()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>
<script type="text/ng-template" id="releasectrl">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div><h5>Do You Want Release This Quotataion.....!<h5></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="popupctrcheck()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>
<script type="text/ng-template" id="generatedInvandVoyInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Voyage and the Invoice Info against the Provision - {{quot}}</legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Voyage</th>
        <th>Invoiced For</th>
        <th>Invoice No</th>
        <th>Invoice Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in getInvandVoyList">
        <td>{{charges.voyage}}</td>
        <td>{{charges.type}}</td>
		<td>{{charges.invoiceNo}}</td>
		<td>{{charges.invoiceAmt}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>