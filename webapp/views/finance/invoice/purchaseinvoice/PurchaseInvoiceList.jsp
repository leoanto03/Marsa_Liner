<style>

#myDIV {
	width: 70%;
	height: 40px;
	background-color: #27c24c21;
	border: 3px dashed blue;
	border-color: green;
	text-align: center;
	color: green;
	font-size: 15px;
	font-family: Arial, Helvetica, sans-serif;
	margin: auto;
}

</style>

<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<%@include file="/views/layout/panel-header.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id" />
		<div class="panel panel-default">
			<div class="form-body form-horizontal">
				<div class="row m-t-sm">

					<div id="myDIV">
						<h4>Supporting file upload is mandatory in manual PIN generation.</h4>
					</div> <br></br>

					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">From
										Invoice No</label>
									<div class="col-md-7">
										<div id="jvCode1"
											class="selectivity-input example-input selectivity-slot bulkPurInvoice.fromPurInvoiceNo">
											<input type="text"
												class="input-sm selectivity-single-select-input"
												nextvalue="validFromDate">
										</div>

									</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">To
										Invoice No</label>
									<div class="col-md-7">
										<div id="jvCode2"
											class="selectivity-input example-input selectivity-slot bulkPurInvoice.toPurInvoiceNo">
											<input type="text"
												class="input-sm selectivity-single-select-input"
												nextvalue="validFromDate">
										</div>

									</div>
								</div>
							</fieldset>

						</div>
						<div class="col-sm-12 col-md-6 col-lg-6">
							<div class="form-group">
								<button class="btn btn-primary" type="button"
									data-ng-click="bulkPrint(bulkPurInvoice.fromPurInvoiceNo,bulkPurInvoice.toPurInvoiceNo);">
									Bulk Print</button>
								<button class="btn btn-success" type="button"
									data-ng-click="viewDraft();">View Draft Records</button>
									  <security:authorize access="hasRole('${form_code}_${delete}')">
									<button class="btn btn-success" type="button" data-ng-click="reversePIN(puchaseInvoiceNo);" ng-if="userDetails.userId !='E453' && userDetails.userId !='E487' && userDetails.userId !='E880' &&
			userDetails.userId !='E755' && userDetails.userId !='E756' && userDetails.userId !='E766' &&
			userDetails.userId !='E785' && userDetails.userId !='E788' && userDetails.userId !='E831'">
								Reverse
								</button>
								</security:authorize>
								<button class="btn btn-success" type="button"
									data-ng-click="copyInvoice(puchaseInvoiceNo);">Copy</button>
								<button class="btn btn-info" type="button"
									data-ng-click="getPINListAll();">View All Records</button>
							
								<%--  <security:authorize access="hasRole('${form_code}_${print}')"> --%>
								 	<button class="btn btn-info"
										ng-click="getPendingApprovalList('${form_code}')" ng-if="userDetails.userId=='M001' || userDetails.userId=='M003' || userDetails.userId=='M018' || userDetails.userId=='E437' || userDetails.userId=='E956' || userDetails.userId=='E1062' || userDetails.userId=='E1318' || userDetails.userId=='E699' || userDetails.userId=='E1144' || userDetails.userId=='E959' || userDetails.userId=='E1140'"
										ng-hide="hideEditIcon">Pending Approval List</button>
							<%-- </security:authorize> --%>

							</div>



						</div>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">Invoice</label>
									<div class="col-md-7">
										<div id="puchaseInvoiceNo"
											class="selectivity-input example-input selectivity-slot puchaseInvoiceNo">
											<input type="text"
												class="input-sm selectivity-single-select-input"
												nextvalue="validFromDate">
										</div>
									</div>
								</div>


							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">From
										Date</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="bulkPurInvoice.fromDate"
											id="fromDate" name="fromDate" />
									</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<label class="col-md-5 control-label  vessel-text">To
										Date</label>
									<div class="col-md-7">
										<ng-bs3-datepicker data-ng-model="bulkPurInvoice.toDate"
											id="toDate" name="toDate" />
									</div>
								</div>

							</fieldset>
						</div>
						<div class="col-sm-12 col-md-3 col-lg-3">
							<fieldset>
								<div class="form-group">
									<button class="btn btn-success" type="button"
										data-ng-click="search();">Search</button>
									&nbsp;
									<button class="btn btn-warning" type="button"
										data-ng-click="exportExcel();">Export Excel</button>
								</div>
								
								<button class="btn btn-primary" type="button"
								data-ng-click="recurringPIN(puchaseInvoiceNo);">Recurring PIN</button>

							</fieldset>
						</div>
					</div>



				</div>
				<div class="col-md-12"
					style="font-size: 14px; padding: 0; color: red;">
					<br> <span> &nbsp;&nbsp;&nbsp; * By default, the list
						 the list displays only the records for the CURRENT YEAR<b></b> records. To view All records click
						"View All Records" button<br>
					<br>
					</span>
				</div>
			</div>

			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
					<table
						class="table table-striped table-bordered table-hover dataTable no-footer"
						width="100%" role="grid" aria-describedby="dt_basic_info">
						<thead class="dataTables-Main-Head">
							<tr>
								<th class="width_1"></th>
								<th class="sorting" st-sort="puchaseInvoiceNo">Invoice No</th>
								<th class="sorting" st-sort="puchaseInvoiceDate">Date</th>
								<th class="sorting" st-sort="supplier">Supplier</th>
								<th class="sorting" st-sort="description">Description</th>
								<th class="sorting" st-sort="Reverse">Reversed For</th>
								<th class="sorting" st-sort="PaymentOrderNo">Payment Order No</th>
								<th class="sorting" st-sort="createdBy">Createdby</th>
								<th class="sorting" st-sort="approvedBy">Approvedby</th>
								<th class="sorting" st-sort="createdBy">TC Amount</th>
								<th class="sorting" st-sort="createdBy">BC Amount</th>
								<th>Action</th>
							</tr>
						</thead>
						<tbody class="dataTables-Main-Body">
							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
								ng-repeat="objPuInvHdrLstBean in displayedCollection">
								<td class=""><label class="i-checks m-b-none"> <input
										type="checkbox" name="post[]"> <i></i>
								</label> <td><span ng-if="objPuInvHdrLstBean.urIsView=='t'">
										<a ng-click="view(objPuInvHdrLstBean.puchaseInvoiceNo)">
			 <span tooltip="{{objPuInvHdrLstBean.puchaseInvoiceNo}}"
											class="tool-tip-span font-blue">{{objPuInvHdrLstBean.puchaseInvoiceNo}}</span>
	         </a>
								</span>
	         <span ng-if="objPuInvHdrLstBean.urIsView=='f'">
	         <span tooltip="{{objPuInvHdrLstBean.puchaseInvoiceNo}}"
										class="tool-tip-span">{{objPuInvHdrLstBean.puchaseInvoiceNo}}</span>
	         </span>
	       </td>
	       <td class="sorting ">{{objPuInvHdrLstBean.puchaseInvoiceDate}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.supplier}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.description}}</td>
	        <td class="sorting ">{{objPuInvHdrLstBean.reversedFor}}</td>
	         <td class="sorting "> 
	       <a href="#/transaction/paymentOrderView/{{objPuInvHdrLstBean.payment_order_no}}" target="_blank">
	       <span tooltip="{{objItem.journalno}}" class="tool-tip-span font-blue ng-scope ng-binding"><b>{{objPuInvHdrLstBean.payment_order_no}}</b></span>
       		</a>
	     </td>
	       <td class="sorting ">{{objPuInvHdrLstBean.createdBy}}</td>
	        <td class="sorting ">{{objPuInvHdrLstBean.approvedby}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.tcTotal | number:2}}</td>
	       <td class="sorting ">{{objPuInvHdrLstBean.bcTotal | number:2}} </td>
	       <td class="sorting" ng-if="objPuInvHdrLstBean.verified && objPuInvHdrLstBean.claimid == 'NO'">
									<!--  ng-if = "objPuInvHdrLstBean.verified && objPuInvHdrLstBean.loginId == 'E108'"> -->
	       <security:authorize access="hasRole('${form_code}_${loc_flag}')">
	       <i class="glyphicon glyphicon-ok-sign text-success text"></i>Verified
	       </security:authorize>
	       
	        <security:authorize access="hasRole('${form_code}_${delete}')" >
	         <span ng-if="objPuInvHdrLstBean.delete == true &&   objPuInvHdrLstBean.loginId != 'E437'">
	          <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deletePIN(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
	         </span>
	        </security:authorize>
	        <a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a> <span ng-if="objPuInvHdrLstBean.fileexist==true"
										data-ng-click="downloadZip(objPuInvHdrLstBean.puchaseInvoiceNo)"
										id="{{objPuInvHdrLstBean.puchaseInvoiceNo}}" title="download"
										class="glyphicon glyphicon-download-alt"
										style="cursor: pointer; color: orange;"></span>
	       </td>
	       <td class="sorting" ng-if="objPuInvHdrLstBean.verified && objPuInvHdrLstBean.claimid == 'YES'">
									<!--  ng-if = "objPuInvHdrLstBean.verified && objPuInvHdrLstBean.loginId == 'E108'"> -->
	       <security:authorize access="hasRole('${form_code}_${loc_flag}')">
	       <i class="glyphicon glyphicon-ok-sign text-success text"></i>Verified
	       </security:authorize>
	       
	        <security:authorize access="hasRole('${form_code}_${delete}')" >
	         <span ng-if="objPuInvHdrLstBean.delete == true &&   objPuInvHdrLstBean.loginId != 'E437'">
	          <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deletePIN(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
	         </span>
	        </security:authorize>
	        <a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a> <span ng-if="objPuInvHdrLstBean.fileexist==true"
										data-ng-click="downloadZip1(objPuInvHdrLstBean.agentCorrectionId)"
										id="{{objPuInvHdrLstBean.agentCorrectionId}}" title="download"
										class="glyphicon glyphicon-download-alt"
										style="cursor: pointer; color: orange;"></span>
	       </td>
	       <td class="sorting" ng-if="!objPuInvHdrLstBean.verified && objPuInvHdrLstBean.claimid == 'NO'">
<%-- 	       <security:authorize access="hasRole('${form_code}_${loc_flag}')">
	       <button ng-model="add" class="btn btn-success"
											class="btn btn-success"
											ng-click="verified(objPuInvHdrLstBean)">
														Verify
													</button>
	       </security:authorize> --%>
	       
	        <security:authorize access="hasRole('${form_code}_${delete}')">
	         <span ng-if="objPuInvHdrLstBean.delete == true &&   objPuInvHdrLstBean.loginId != 'E437'">
	          <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deletePIN(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
	         </span>
	        </security:authorize>
	        <a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a> <span ng-if="objPuInvHdrLstBean.fileexist==true"
										data-ng-click="downloadZip(objPuInvHdrLstBean.puchaseInvoiceNo)"
										id="{{objPuInvHdrLstBean.puchaseInvoiceNo}}" title="download"
										class="glyphicon glyphicon-download-alt"
										style="cursor: pointer; color: orange;"></span>
	       </td>
	       <td class="sorting" ng-if="!objPuInvHdrLstBean.verified && objPuInvHdrLstBean.claimid == 'YES'">
	       <security:authorize access="hasRole('${form_code}_${loc_flag}')">
	       <button ng-model="add" class="btn btn-success"
											class="btn btn-success"
											ng-click="verified(objPuInvHdrLstBean)">
														Verify
													</button>
	       </security:authorize>
	       
	        <security:authorize access="hasRole('${form_code}_${delete}')">
	         <span ng-if="objPuInvHdrLstBean.delete == true &&   objPuInvHdrLstBean.loginId != 'E437'">
	          <i class="fa fa-trash-o text-danger-dker text"
											data-ng-click="deletePIN(objPuInvHdrLstBean.puchaseInvoiceNo,$index)"></i>
	         </span>
	        </security:authorize>
	         <a id="RPTExport" style="display: none" ng-href="{{fileName1}}" download="{{fileName}}"></a> <span ng-if="objPuInvHdrLstBean.fileexist==true"
										data-ng-click="downloadZip1(objPuInvHdrLstBean.agentCorrectionId)"
										id="{{objPuInvHdrLstBean.agentCorrectionId}}" title="download"
										class="glyphicon glyphicon-download-alt"
										style="cursor: pointer; color: orange;"></span>
	       </td>
	      
								</tr>
	     </tbody>
	    </table>
	   </div>
	      <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
	  </div> <!-- /panel-body -->
  </div>
 </div>
</div>
 <script type="text/ng-template" id="fileModal">

<div class="modal-header"> File Upload</div>
<div class="row">
	<div class="col-lg-12">
		<div class="col-lg-12">
			<!--<input type="file"  class="form-control btn-primary" id="file" name="file">-->
			<input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadPIFile(this)"  accept=".xls,.xlsx,.xlsm" />
		</div>
	</div> 
</div>
<div class="modal-footer">
	<button class="btn btn-info" type="button" ng-click="uploadPIStatement()">OK</button>
	<button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
</div>
 </script>