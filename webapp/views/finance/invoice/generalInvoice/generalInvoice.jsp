<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
			<div class="panel panel-default panel-default-form ">
				<%@include file="/views/layout/panel-header-form.jsp"%>
			</div>
			<!-- /panel-heading -->
			<%-- <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a> Finance </a></li>
				<li><a>Invoice</a></li>
				<li><a>Invoice View</a></li>
			</ol> -->
		</div> --%>
		</div>
	</div>

	<div class="panel panel-default">
		<!-- 		<div class="panel-heading font-bold">Invoice View</div>
 -->
		<div class="form-body form-horizontal">
			<div class="row m-t-sm">
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group">
							<label class="col-md-5 control-label  vessel-text">Vessel <span style="color: red;"> *</span></label>
							<div class="col-md-6">
								<selectivity list="vesselList"
									property="generalinvoice.vesselid" id="vesselid"
									object="vesselObj"></selectivity>
							</div>
						</div>

						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Pol</label>
							<div class="col-md-6">
								<selectivity list="portList" property="generalinvoice.pol"
									id="pol"></selectivity>
							</div>
						</div>
						<div class="form-group">
							<label class="col-md-5 control-label">Invoice</label>
							<div class="col-md-6 inputGroupContainer">
								<input type="text" data-ng-model="generalinvoice.invoiceNo"
									class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
							</div>
						</div>

					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">
					<fieldset>
						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Voyage</label>
							<div class="col-md-6">
								<selectivity list="voyageList"
									property="generalinvoice.voyageCode" id="voyageCode"></selectivity>
							</div>
						</div>

						<div class="form-group hidden-group">
							<label class="col-md-5 control-label">Pod</label>
							<div class="col-md-6">
								<selectivity list="portList" property="generalinvoice.pod"
									id="pod"></selectivity>
							</div>
						</div>



					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4 ">


					<div class="form-group">
						<label class="col-md-5 control-label">Payer</label>
						<div class="col-md-6">
							<selectivity list="payerList" property="generalinvoice.payerCode"
								id="payerCode"></selectivity>
						</div>
					</div>

					<div class="form-group">
						<label class="col-md-5 control-label">Customer</label>
						<div class="col-md-6">
							<selectivity list="customerList"
								property="generalinvoice.mloCode" id="mloCode"></selectivity>
						</div>
					</div>

				</div>
			</div>
		</div>
		<div align="center">
			<div class="row panel-body">

				<div class="col-md-12 ">
					<security:authorize access="hasRole('${form_code}_${search}')">
						<button class="btn btn-success" type="button"
							data-ng-click="searchInvoiceDtl();">
							<i class="fa fa-search"></i> Search
						</button>

						<button class="btn btn-info" type="reset" class="btn btn-success"
							ng-click="formreset()">
							<i class="fa fa-undo"> </i>Reset
						</button>


						<button class="btn btn-primary" type="button"
							data-ng-click="bulkPrint(rowCollection);">Bulk Print</button>
						<button id="exportXl" class="btn btn-primary"
							data-ng-click="excelNew(generalinvoice);" type="button">
							<i class="fa fa-print"></i> Export Excel
						</button>
						<button class="btn btn-info" type="button"
							data-ng-click="getGIListAll();">View All Records
						</button>
						<button class="btn btn-primary" type="button"
							data-ng-click="getPendingApprovalList()">
							<i class="fa fa-btn"></i> Pending Approval List
						</button>
						<!-- <button class="btn btn-primary" type="button"
							data-ng-click="getEnvoiceList()">
							<i class="fa fa-btn"></i> Malaysia E-Invoice Submission
						</button> -->

						<!-- 
						 		<button class="btn btn-info" style=" background-color: #ec694a; border-color: #ec694a;" ng-click="sendEDI();"  type="button">
        <i class="fa"></i>
        Send EDI
       </button>		 -->
					</security:authorize>
				</div>
				<div class="col-md-12"
					style="font-size: 14px; padding: 0; color: red;">
					<br> <span> &nbsp;&nbsp;&nbsp; * By Default List
						displays only <b>Last 10-Days invoice</b> will be shown. To view All records click
						"<b>View All Records</b>" button or use Search for old invoices<br>
					<br>
					</span>
				</div>
			</div>
		</div>
	</div>
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection" style="overflow-x: auto;">
		<div
			class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold">
			<%@include file="/views/layout/panel-header-no-breadcrumb.jsp"%>
		</div>
		<div class="panel-body float-left padding-0">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_1"></th>
							<th class="sorting width_10" st-sort="invoiceno">Inv No</th>
							<th class="sorting width_20" st-sort="invoicedt">Inv Date</th>
							<th class="sorting width_25" st-sort="customer">Customer</th>
							<th class="sorting width_25" st-sort="mlo">Payer</th>
							<th class="sorting width_25" st-sort="mlo">Narration</th>
							<th class="sorting width_8" st-sort="blrelated">BL Rel</th>
							<th class="sorting width_8" st-sort="dfrelated">DF Rel</th>
							<!-- <th class="sorting width_10" st-sort="VesselCode">Vessel</th>
							<th class="sorting width_12" st-sort="Voyage">Voyage</th>
							<th class="sorting width_8" st-sort="bl">BL / LO No</th> -->
							<th class="sorting width_8" st-sort="QuotationNumber">Quotation No</th>
							<th class="sorting width_8" st-sort="currencyCode">Currency</th>
							<th class="sorting width_10" st-sort="exchangeRate">Exchange Rate</th>
							<th class="sorting width_8" st-sort="totalTCamount">TC Amount</th>
							<th class="sorting width_8" st-sort="totalBCamount">BC Amount</th>
							<th class="sorting width_10" st-sort="createdBy">Created By</th>
						
						    <th class="width_15">Action</th>
							<security:authorize access="hasRole('${form_code}_${loc_flag}')">
								<th class="width_15">Verify</th>
							</security:authorize>
							    <th class="width_15">Vsl/Voyinc</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="(trIndex,objTranslationItem) in displayedCollection">
							 <td class="width_1 text-center"><label
							
								class="i-checks m-b-none"> <input type="checkbox"
									name="selectedTypes[]" ng-model="objTranslationItem.check">
									<i></i>
							</label></td>
							<!-- <td class="" cs-select="objTranslationItem"></td> -->
							<td><span ng-if="objTranslationItem.urIsView=='t'"> <a
									ng-click="view(objTranslationItem.InvoiceNo)"> <span
										tooltip="{{objTranslationItem.InvoiceNo}}"
										class="tool-tip-span font-blue">{{objTranslationItem.InvoiceNo}}</span>
								</a></span> <span ng-if="objTranslationItem.urIsView=='f'"> <span
									tooltip="{{objTranslationItem.InvoiceNo}}"
									class="tool-tip-span">{{objTranslationItem.InvoiceNo}}</span>
							</span></td>
							<!-- <td>
	         <span tooltip="{{objTranslationItem.InvoiceNo}}" class="tool-tip-span" ng-bind="objTranslationItem.InvoiceNo"></span>
	       </td> -->
							<td><span tooltip="{{objTranslationItem.InvoiceDate}}"
								class="tool-tip-span" ng-bind="objTranslationItem.InvoiceDate"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.CustomerName}}"
								class="tool-tip-span" ng-bind="objTranslationItem.CustomerName"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.MloName}}"
								class="tool-tip-span" ng-bind="objTranslationItem.MloName"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.Subject}}"
								class="tool-tip-span" ng-bind="objTranslationItem.Subject"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.BlRelated}}"
								class="tool-tip-span" ng-bind="objTranslationItem.BlRelated"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.dfRelated}}"
								class="tool-tip-span" ng-bind="objTranslationItem.dfRelated"></span>
							</td>
							<!-- <td><span tooltip="{{objTranslationItem.VesselCode}}"
								class="tool-tip-span" ng-bind="objTranslationItem.VesselCode"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.Voyage}}"
								class="tool-tip-span" ng-bind="objTranslationItem.Voyage"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.bl}}"
								class="tool-tip-span" ng-bind="objTranslationItem.bl"></span>
							</td>		 -->						
							<td><span tooltip="{{objTranslationItem.QuotationNumber}}"
								class="tool-tip-span" ng-bind="objTranslationItem.QuotationNumber"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.currencyCode}}"
								class="tool-tip-span" ng-bind="objTranslationItem.currencyCode"></span>
							</td>
							<td align="right"><span tooltip="{{objTranslationItem.exchangeRate}}" 
								class="tool-tip-span" ng-bind="objTranslationItem.exchangeRate"></span>
							</td>
							<td align="right" ><span tooltip="{{objTranslationItem.totalTCamount}}"
								class="tool-tip-span"  ng-bind="objTranslationItem.totalTCamount | number:2"></span>
							</td>
							<td align="right" ><span tooltip="{{objTranslationItem.totalBCamount}}"
								class="tool-tip-span" ng-bind="objTranslationItem.totalBCamount | number:2"></span>
							</td>
							<td><span tooltip="{{objTranslationItem.createdBy}}"
								class="tool-tip-span" ng-bind="objTranslationItem.createdBy"></span>
							</td>

							<td class="td-actions text-center">
						
							<security:authorize
									access="hasRole('${form_code}_${modify}')">
									<span class="padding-both-side-2"
										ng-if="objTranslationItem.urIsEdit=='true'"> <i
										class="fa fa-pencil text-success text"
										data-ng-click="editRowBtn(objTranslationItem.InvoiceNo)"
										tooltip="Edit"></i>
									</span>
								</security:authorize> <security:authorize access="hasRole('${form_code}_${delete}')">
									<!-- <span class="padding-both-side-2"
										ng-if="objTranslationItem.urIsDelete=='true'"> <i
										class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.InvoiceNo)"
										tooltip="Delete"></i>
									</span> -->
									
									<span class="padding-both-side-2"
										ng-if="objTranslationItem.isLast=='Y'"> <i
										class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.InvoiceNo)"
										tooltip="Delete"></i>
										
									 	</span>
												<span class="line-height-30 cursor-pointer"
														ng-if="objTranslationItem.dfRelated=='Y'">
												<i class="fa fa-expand"	data-ng-click="showDFBLPopup(objTranslationItem.InvoiceNo)" title="Allocate DF BL">
													 </i>
												</span>
									 
								
								</security:authorize> 
								
								<!-- {{objTranslationItem.urIsDelete}} -->
								<!-- <span class="padding-both-side-2"
										ng-if="objTranslationItem.urIsDelete=='true'"> <i
										class="fa fa-trash-o text-danger-dker text"
										data-ng-click="deleteRow(objTranslationItem.InvoiceNo)"
										tooltip="Delete"></i>
									</span> -->
								
								<security:authorize access="hasRole('${form_code}_${print}')">  
								    &nbsp;&nbsp;<span
										ng-click="printGeneralInvoiceDiv(objTranslationItem.InvoiceNo)"
										id="{{objTranslationItem.InvoiceNo}}"
										class=" glyphicon glyphicon-print "
										style="cursor: pointer; color: gray;"></span>
								</security:authorize> &nbsp;&nbsp; <%--  <security:authorize access="hasRole('${form_code}_${send_mail}')"> --%>
								<%-- Mail icon TEMPORARILY DISABLED - 2026-05-10 -
								     general invoice mails went out via the same template
								     family that had incorrect bank details (Simamarine) and
								     incorrect branding (WAVES). Trigger commented out until
								     templates are corrected and a send-time guard is added.
								     To re-enable, simply remove this JSP-comment wrapper. --%>
								<%--
								<span class="padding-both-side-2"><i
									class="icon-envelope red"
									data-ng-click="sendMail(objTranslationItem.InvoiceNo)"
									style="cursor: pointer; color: gray;"></i></span>
								--%>
								</td>
							<td class="td-actions text-center"
								ng-if="objTranslationItem.verified"><security:authorize
									access="hasRole('${form_code}_${loc_flag}')">
									<i class="glyphicon glyphicon-ok-sign text-success text"></i>Verified
	       </security:authorize></td>
	       
	       
	       <td class="td-actions text-center"
								ng-if="!objTranslationItem.verified && !objTranslationItem.InvoiceNo.includes('GSUGI')"><security:authorize
									access="hasRole('${form_code}_${loc_flag}')">
									<button ng-model="add" class="btn btn-success"
										class="btn btn-success"
										ng-click="verified(objTranslationItem)">Verify</button>
					 	</security:authorize></td> 
								
	   
					 <td> 
					 
						
				 <!-- 	<label for="chkvoyage"> <input id="chkPassport" type="checkbox" ng-model="chkvoyage"  ng-click ="Checkvoyage()"  checked="checked"/></label>
					  -->
					 
					 
       		 
        
        
        
     
        <label class="i-checks" ng-if="!objTranslationItem.InvoiceNo.includes('GSUGI')"  style="padding-left: 6%;"> <input type="checkbox" class="checkbox style-0" ng-true-value='true' ng-false-value='false'
							ng-model="objTranslationItem.chkvoyage" name="checkvoyage{{trIndex}}" id="chkvoy{{trIndex}}" ng-change ="Checkvoyage(objTranslationItem.chkvoyage)"/> <i></i>
										</label>
					 
					
										
					</td>  
					
					
					
					
					 	
					 	
					 	
					 	
		
						</tr>
					</tbody>
				</table>
			</div>

			<footer class="panel-footer panel-footer-list">
				<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>

</div>
<script type="text/ng-template" id="generalInvoiceDeleteModal">

<div class="modal-header"> Are you sure to delete? </div>
<div class="row">
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="DeleteConfirm()">OK</button>
	<button class="btn btn-danger" ng-click="closeGeneralInvoiceDeleteDialog()">Cancel</button>
</div>
 </script>