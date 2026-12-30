<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
  #excTeus:hover {
    cursor: pointer;
  }
</style>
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
								<label class="control-label col-md-5">Valid From Month</label>
								<div class="col-md-7">
									<selectivity list="monthList"
										property="quotation.validFromMonth" id="fromMonth"
										object="month"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="control-label col-md-5">Valid From Year</label>
								<div class="col-md-7">
									<selectivity list="yearList"
										property="quotation.fromYear" id="fromYear"
										object="fromYear"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">SECTOR</label>
								<div class="col-md-7">
<!-- 									<div class="input-group"> -->
										<select id="sector" multiple="multiple" name="sector"
										ng-model="quotation.lsec"
										ng-options="option.id for option in sectorList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in sectorList"
											value="{{getsectorId(option)}}"
											data-ng-bind-template="{{option.sector}}"></option>
									</select>
<!-- 									</div> -->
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

							<div class="form-group">
								<label class="control-label col-md-5">Valid To Month</label>
								<div class="col-md-7">
									<selectivity list="monthList" property="quotation.validToMonth"
										id="toMonth" object="month"></selectivity>
								</div>
							</div>
							
							<div class="form-group">
								<label class="control-label col-md-5">Valid To Year</label>
								<div class="col-md-7">
									<selectivity list="yearList"
										property="quotation.toYear" id="toYear"
										object="toYear"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">DF Voyage</label>
								<div class="col-md-7">
									<!-- <selectivity list="voyageList" property="quotation.voyage" id="voy_id"
										object="voyage" ng-model="quotation.voyage"></selectivity> -->
									<select id="voy_id" multiple="multiple" name="voyage"
										ng-model="quotation.lvoy"
										ng-options="option.id for option in voyageList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in voyageList"
											value="{{getsectorId(option)}}"
											data-ng-bind-template="{{option.voyage}}"></option>
									</select>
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
							
							<div class="form-group">
								<label class="col-md-5 control-label">Status</label>
								<div class="col-md-7">
									<selectivity list="statusList"
										property="quotation.status" id="status"
										form-name="phcForCustomerForm" friendly-name="Status"
										name="status" ng-model="quotation.status"></selectivity>
								</div>
							</div>

						</fieldset>
					</div>

				</div>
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
								ng-click="excessBuild()">Excess Invoiced</button>
							<!-- <a id="fMCustomerWiseExcelLink" stype="display:none" href="filePath/PendingExcessInvoice.xlsx" download="PendingExcessInvoice.xlsx"></a> -->
							<button class="btn btn-success" type="button"
								id="fMCustomerWiseExcelLink" ng-click="pendingExcess()">Pending
								Excess Invoice</button>
							<button class="btn btn-success" type="button"
								ng-click="inActive()">Inactive Quotes</button>

							<security:authorize access="hasRole('${form_code}_${export}')">
								<button class="btn btn-success" type="button" ng-click="excelExport()">Excel Export</button>
							</security:authorize>

<div class="excel"></div>


						</div>
					</div>
				</div>
				<div class="row m-t-sm">
				<div class="col-sm-12 col-md-12 col-lg-12 ">
						<label class="col-md-12 control-label" style=" color: red;font-size: 18px;">* By Default only the last 1000 quotes will be shown. Please use search for old Quotes!</label>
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
				<li><a> Dead Freight Quotation List</a></li>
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
							<th class="sorting width_12" st-sort="quotationNo">Quotation
								No</th>
							<th class="sorting width_10" st-sort="customerCode">CUSTOMER</th>
							<th class="sorting width_10" st-sort="sectorName">Sector</th>
							<th class="sorting width_10" st-sort="voyage">Voyage</th>
							<th class="sorting width_10" st-sort="pol">START PORT</th>
							<!-- <th class="sorting width_10" st-sort="pod">POD</th> -->
							<th class="sorting width_10" st-sort="dfTeus">DF Teus</th>
							<th class="sorting width_10" st-sort="dfTeus">DF Excess Teus</th>
							<th class="sorting width_10" st-sort="dfRate">DF Rate</th>
							<th class="sorting width_10" st-sort="option">Contract Type</th>
							<th class="sorting width_10" st-sort="sailingDate">Sailing
								Dt.</th>
							<th class="sorting width_10" st-sort="createdDate">Created
								Dt.</th>
							<th class="sorting width_10" st-sort="dfInvoiceNo">DF Inv.
								No.</th>
							<th class="sorting width_10" st-sort="excessInvoiceNo">Excess
								Inv. No.</th>
							<th class="sorting width_10" st-sort="dfInvoiceNo">Credit Note No.</th>
							<th class="sorting width_10" st-sort="excessInvoiceNo">Debit Note No.</th>
							<th class="sorting width_28" st-sort="remarks">Remarks</th>
							<th class="sorting width_10" st-sort="validFrom1">Valid From</th>
							<th class="sorting width_10" st-sort="validTill1">Valid Till</th>
							<th class="sorting width_10" st-sort="refQuote">Reference Quote</th>
							<th class="sorting width_10" st-sort="isDraft">Is Draft</th>
							<th class="sorting width_10" st-sort="completionDate">Completion Date</th>
							<th class="sorting width_10" st-sort="isFileAtta">Files Attached</th>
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
								href="#/deadFreightQuotation/view/{{objTranslationItem.quotationNo}}">
									<span tooltip="{{objTranslationItem.quotationNo}}"
									class="tool-tip-span">{{objTranslationItem.quotationNo}}</span>
							</a></td>
							<td><span tooltip="{{objTranslationItem.customerCode}}"
								class="tool-tip-span">{{objTranslationItem.customerCode}}</span>
							</td>
							<td><span tooltip="{{objTranslationItem.sectorName}}"
								class="tool-tip-span">{{objTranslationItem.sectorName}}</span></td>
							<td><span tooltip="{{objTranslationItem.voyage}}"
								class="tool-tip-span">{{objTranslationItem.voyage}}</span></td>
							<td><span tooltip="{{objTranslationItem.pol}}"
								class="tool-tip-span">{{objTranslationItem.pol}}</span></td>
							<!-- <td><span tooltip="{{objTranslationItem.pod}}"
								class="tool-tip-span">{{objTranslationItem.pod}}</span></td> -->
							<td><span tooltip="{{objTranslationItem.dfTeus}}"
								class="tool-tip-span">{{objTranslationItem.dfTeus}}</span></td>
							<td><span id="excTeus" ng-click="doSubmit(objTranslationItem,'submitViewDF')" tooltip="{{objTranslationItem.dfExcTeus}}" class="tool-tip-span font-blue ng-scope ng-binding"
								class="tool-tip-span">{{objTranslationItem.dfExcTeus}}</span></td>
							<td><span tooltip="{{objTranslationItem.dfRate}}"
								class="tool-tip-span">{{objTranslationItem.dfRate}}</span></td>
							<td><span tooltip="{{objTranslationItem.option}}"
								class="tool-tip-span">{{objTranslationItem.option}}</span></td>
							<td><span tooltip="{{objTranslationItem.sailingDate}}"
								class="tool-tip-span">{{objTranslationItem.sailingDate}}</span></td>
							<td><span tooltip="{{objTranslationItem.createdDate}}"
								class="tool-tip-span">{{objTranslationItem.createdDate}}</span></td>
							<td><a
								href="#/invoice/generalinvoice/view/{{objTranslationItem.dfInvoiceNo}}"
								target="_blank"> <span
									tooltip="{{objTranslationItem.dfInvoiceNo}}"
									class="tool-tip-span font-blue ng-scope ng-binding">{{objTranslationItem.dfInvoiceNo}}</span></a></td>
							<td><a
								href="#/invoice/generalinvoice/view/{{objTranslationItem.excessInvoiceNo}}"
								target="_blank"> <span
									tooltip="{{objTranslationItem.excessInvoiceNo}}"
									class="tool-tip-span font-blue ng-scope ng-binding">{{objTranslationItem.excessInvoiceNo}}</span></a></td>
							<td><span
								ng-repeat="id in objTranslationItem.cnNo.split(',')"> <a
									href="#/transaction/creditnotehdr/view/{{id}}" target="_blank">
										<span tooltip="{{objTranslationItem.cnNo}},{{objTranslationItem.cnNoExc}}" style="color: red !important;"
												class="tool-tip-span font-blue ng-scope ng-binding">
											{{id}} </span>
								</a> <span style="display: none;" ng-if="!$last">, </span> <!-- Add a comma separator between IDs, but not after the last one -->
							</span></td>
							<!-- <td><a
								href="#/transaction/debitnote/view/{{objTranslationItem.dbNo}}"
								target="_blank"> <span
									tooltip="{{objTranslationItem.excessInvoiceNo}}" style="color: forestgreen !important;
									class="tool-tip-span font-blue ng-scope ng-binding">{{objTranslationItem.dbNo}},{{objTranslationItem.dbNoExc}}</span></a></td> -->
							<td><span
								ng-repeat="id in objTranslationItem.dbNo.split(',')"> <a
									href="#/transaction/debitnote/view/{{id}}" target="_blank">
										<span
										tooltip="{{objTranslationItem.dbNo}},{{objTranslationItem.dbNoExc}}"
										style="color: forestgreen !important;"
										class="tool-tip-span font-blue ng-scope ng-binding">
											{{id}} </span>
								</a> <span style="display: none;" ng-if="!$last">, </span> <!-- Add a comma separator between IDs, but not after the last one -->
							</span></td>
							<td><span tooltip="{{objTranslationItem.remarks}}"
								class="tool-tip-span">{{objTranslationItem.remarks}}</span></td>

							<td><span tooltip="{{objTranslationItem.validFrom}}"
								class="tool-tip-span">{{objTranslationItem.validFrom}}</span></td>

							<td><span tooltip="{{objTranslationItem.validTill}}"
								class="tool-tip-span">{{objTranslationItem.validTill}}</span></td>
								<td><a
								href="#/deadFreightQuotation/view/{{objTranslationItem.refQuote}}">
									<span tooltip="{{objTranslationItem.refQuote}}"
									class="tool-tip-span">{{objTranslationItem.refQuote}}</span>
							</a></td>
							<td><span tooltip="{{objTranslationItem.isDraft}}"
								class="tool-tip-span">{{objTranslationItem.isDraft}}</span></td>
							<td><span tooltip="{{objTranslationItem.completionDate}}"
								class="tool-tip-span">{{objTranslationItem.completionDate}}</span></td>
							<td class="text-center"><span tooltip="{{objTranslationItem.isFileAtta}}"
								class="tool-tip-span">{{objTranslationItem.isFileAtta}}</span></td>
							<td class="td-actions text-center"><security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span ng-if="objTranslationItem.dfInvoiceNo=='' || objTranslationItem.dfInvoiceNo==null || objTranslationItem.dfInvoiceNo=='-'"> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRowBtn(objTranslationItem.quotationNo)"
										tooltip="Edit"></i>
									</span>
									<span ng-if="(objTranslationItem.dfInvoiceNo!='' && objTranslationItem.dfInvoiceNo!=null && objTranslationItem.dfInvoiceNo!='-') && (objTranslationItem.excessInvoiceNo=='' || objTranslationItem.excessInvoiceNo==null || objTranslationItem.excessInvoiceNo=='-')"> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRowBtnExcess(objTranslationItem.quotationNo)"
										tooltip="Edit"></i>
									</span>
									<span ng-if="(objTranslationItem.dfInvoiceNo!='' && objTranslationItem.dfInvoiceNo!=null && objTranslationItem.dfInvoiceNo!='-') && (objTranslationItem.excessInvoiceNo!='' && objTranslationItem.excessInvoiceNo!=null && objTranslationItem.excessInvoiceNo!='-')"> <i class="fa  fa-pencil text-success text"
										data-ng-click="editRowBtnInvoiced(objTranslationItem.quotationNo)"
										tooltip="Edit"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<span ng-if="objTranslationItem.dfInvoiceNo=='' || objTranslationItem.dfInvoiceNo==null"> <i class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.quotationNo,$index)"
										tooltip="Delete"></i>
									</span>
								</security:authorize> <span data-toggle="tooltip" title="Save As" class="text-right"
								style="margin-left: 10px;"> <i
									class="fa fa-floppy-o text-info-dker text"
									data-ng-click="copyRow(objTranslationItem.quotationNo)"></i>
									</span>
									<security:authorize access="hasRole('${form_code}_${add}')">
							 <span data-toggle="tooltip" title="Hold" class="text-right" ng-if="!objTranslationItem.holdrelease" >
                                        <i  class="fa fa-pause"   style="font-size:12px;color:red"  type="button"  ng-click="holdbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index, objTranslationItem)"></i>  </span>
                                        </security:authorize>
                           <security:authorize access="hasRole('${form_code}_${loc_flag}')">
                             <span data-toggle="tooltip" title="Release" class="text-right" ng-if="objTranslationItem.holdrelease">
	                                  	<i  class="fa fa-play" type="button" ng-click="relsbutton(objTranslationItem.quotationNo,objTranslationItem.qpp_id,$index, objTranslationItem)"></i>  </span>
							</security:authorize>
							</td>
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