<!-- <style>
table.dataTable thead .sorting:after {
	content: "";
}

.main_container {
	overflow: auto;
}

.datetimepicker {
	width: auto;
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control
	{
	background: white !important;
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style> -->
<style>
.ngdialog {
	z-index: 0 !important;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<div class="panel-body">
					<form name="purchaseInvoiceForm" class="form-horizontal">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset ng-disabled="viewDisable">


									<div class="form-group">
										<label class="col-md-5 control-label bold">Draft Invoice No
										</label>
										<div class="col-md-7">
											<label class="form-label-control"
												ng-bind="purchaseInvoiceData.puchaseInvoiceNo"></label>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label bold"> Company </label>
										<div class="col-md-7">
											<label class="form-label-control"
												ng-bind="purchaseInvoiceData.companyName"></label>
										</div>
									</div>



									<div class="form-group">
										<label class="col-md-5 control-label bold"> Party
											Invoice No </label>
										<div class="col-md-7">
											<label class="control-label"
												ng-bind="purchaseInvoiceData.partyInvoiceNo"></label>
										</div>
									</div>


									<div class="form-group">
										<label class="col-md-5 control-label bold"> Currency </label>
										<div class="col-md-7">
											<label class="control-label"
												ng-bind="purchaseInvoiceData.currency"></label>
										</div>
									</div>

									<div class="form-group">
										<label class="control-label col-md-5 bold">Description</label>
										<div class="col-md-7">
											<label class="control-label"
												ng-bind="purchaseInvoiceData.description"></label>
										</div>
									</div>
									
									<div class="form-group">
										<label class="control-label col-md-5">To be reflected in MSA</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="purchaseInvoiceData.msaFlag" disabled = "true">
											<i></i>
										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset ng-disabled="viewDisable">

									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5 bold">Invoice
											Date</label> <label class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.puchaseInvoiceDate"></label>
									</div>


									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5 bold">Party
											Invoice Date</label> <label class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.partyInvoiceDate"></label>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label bold"> Exchange
											Rate </label> <label class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.exchangeRate"></label>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label bold"> TC Amount</label>
										<label class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.totalTCamount"></label>
									</div>

									<div class="form-group" ng-if = "purchaseInvoiceData.countcheck=='YES'">
										<label class="col-md-5 control-label bold">Attached
											Files</label>
										<!-- <div class=""
											ng-repeat="(tIndex, filelist) in purchaseInvoiceData.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
											{{filelist.filepath}}
												href="{{filelist.filepath}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{tIndex+1}} ) <a
												ng-click="downloadNewFile(tIndex)" style="color: green">{{filelist.filename}}</a>
											<br>

										</div> -->
										
										
										<div class="col-sm-12 col-md-12 col-lg-12c" ng-if = "purchaseInvoiceData.claimid=='NO'">
										<div class=""
											ng-repeat="(tIndex, filelist) in purchaseInvoiceData.fileList">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} )
												<a href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
									
									<div class="col-sm-12 col-md-12 col-lg-12c" ng-if = "purchaseInvoiceData.claimid=='YES'">
										<div class=""
											ng-repeat="(tIndex, filelist) in purchaseInvoiceData.fileList">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="filePath/{{purchaseInvoiceData.agentCorrectionId}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} )
												<a href="filePath/{{purchaseInvoiceData.agentCorrectionId}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

										</div>
									</div>
										
										
									</div>

									<div class="form-group" ng-if = "purchaseInvoiceData.countcheck=='NO'">
										<label class="col-md-5 control-label">File Upload <span
											style="color: red;"> * </span></label>
										<div class="col-md-7">
											<div class="input-group">
												<input type="file" class="form-control btn-primary"
													name="excelfile" ng-model="excelfile"
													onchange="angular.element(this).scope().uploadFile(this)" />

												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-disabled="purchaseInvoiceData.addblock" ng-click="adduploadfiles()" data-toggle="tooltip"
														title="Add File" form-name="purchaseInvoiceForm">
														<i class="fa fa-plus"></i>
													</button>
												</span>
											</div>
										</div>
									</div>

									<div class="col-sm-12 col-md-12 col-lg-12c" ng-if = "purchaseInvoiceData.countcheck=='NO'">
										<div class=""
											ng-repeat="(tIndex, filelist) in purchaseInvoiceData.fileList">
											{{tIndex+1}} ) <a style="color: green">
												{{filelist.filename}}</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>

										</div>
									</div>

								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset ng-disabled="viewDisable">
									<div class="form-group">
										<label class="col-md-5 control-label bold"> Supplier </label>
										<label class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.supplierName"></label>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label bold"> Purchase
											Order No </label> <label class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.purchaseOrderNo"></label>
									</div>

									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5 bold">Due
											Date</label> <label class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.dueDate"></label>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label bold"> BC
											Amount({{purchaseInvoiceData.companyCurrency}})</label> <label
											class="col-md-7 control-label"
											ng-bind="purchaseInvoiceData.totalBCamount"></label>
									</div>
									
									<!-- Is Trade Transaction 
									<div class="form-group">
										<label class="control-label col-md-5 ">Is Trade Transaction</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-bind="purchaseInvoiceData.tradeflag" disabled="true">
											<i></i>
										</div>
									</div>
									-->

								</fieldset>

							</div>
						</div>
						<div class="table-responsive clear" style="overflow-x:auto;">
							<table class="table table-striped b-t b-light">
								<thead>
									<tr>
										<th colspan=1 class="width_1 text-center">SI.No</th>
										<th colspan=1 class="width_11 text-center">Company</th>
										<th colspan=1 class="width_11 text-center">Account Name</th>
										<th colspan=1 class="width_10 text-center">Sub Account Code</th>
										<th colspan=1 class="width_8 text-center">Short Details</th>
										<th colspan=1 class=" width_7 text-center">Currency</th>
										<th colspan=1 class=" width_6 text-center">Rate</th>
										<th colspan=1 class=" width_5 text-center">Vat %</th>
										<th colspan=1 class="width_8 text-center">Local Amt(AED)</th>
										<th colspan=1 class="width_8 text-center">TC Amt</th>
										<th colspan=1 class="width_8 text-center">BC Amt ({{purchaseInvoiceData.companyCurrency}})</th>
										<th colspan=1 class="width_8 text-center">Vat TC</th>
										<th colspan=1 class="width_8 text-center">Vat BC</th>
									</tr>
								</thead>
								<tbody
									ng-repeat="(trIndex, row) in purchaseInvoiceData.purchaseInvoiceDetail"
									ng-controller="purinvtableCtrlView">
									<tr>
										<td><label class="m-b-none" ng-model="row.siNo"></label></td>

										<td><label class="col-md-7 " ng-bind="row.companyName"></label>
										</td>

										<td><label class="col-md-7 "
											ng-bind="row.accountHeadName"></label></td>
										<td><label class="col-md-7 " ng-bind="row.subAccountName"></label>
										</td>

										<td><label class="col-md-7 " ng-bind="row.shortDetail"></label>
										</td>

										<td><label class="col-md-7 " ng-bind="row.currency"></label>
										</td>

										<td><label class="col-md-7 " ng-bind="row.exchangeRate"></label>
										</td>
										<td><label class="col-md-7 ">{{row.vatOption=='OOS' ? 'Out of Scope' : (row.vatOption=='' ? '' : row.vatOption+'%')}}</label>
										</td>
										<td><label class="col-md-7 " ng-bind="row.localAmt | number:2"></label>
										</td>
										<td><label class="col-md-7 " ng-bind="row.tcAmount | number:2"></label>
										</td>
										<td><label class="col-md-7 " ng-bind="row.bcAmount | number:2"></label>
										</td>
										<td><label class="col-md-7 " ng-bind="row.vatTaxAmount | number:2"></label>
										</td>
										<td><label class="col-md-7 " ng-bind="row.vatTaxBcAmount | number:2"></label>
										</td>

									</tr>

									<tr>
										<td colspan="13">
											<div class="col-sm-12">
												<!-- Attributes list -->
												<!-- <div class="col-sm-3" >
							        	<label class="col-md-5 control-label"> Attriutes </label>
							        	</div> -->
												<div class="col-sm-2 padding-top-5" ng-if="row.isVoyage">
													<label class="col-md-5 control-label bold"> Voyage

													</label>
													<div class="col-md-7">
														<label class="col-md-7 w-s-no line-height-30"
															ng-bind="row.voyageName"></label>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isVessel">
													<label class="col-md-5 control-label bold"> Vessel

													</label>
													<div class="col-md-7">
														<label class="col-md-7 line-height-30"
															ng-bind="row.vesselName"></label>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isService">
													<label class="col-md-5 control-label bold"> Service

													</label>
													<div class="col-md-7">
														<label class="col-md-7 line-height-30"
															ng-bind="row.sectorName"></label>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isEmployee">
													<label class="col-md-5 control-label bold">
														Employee </label>
													<div class="col-md-7">
														<selectivity list="employeeList"
															property="row.employeeCode" id="employeeCode{{trIndex}}"
															disabled="true"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isPort">
													<label class="col-md-5 control-label bold"> Port </label>
													<div class="col-md-7">
														<selectivity list="portList" property="row.portCode"
															id="portCode{{trIndex}}" disabled="true"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isPortSequence">
													<label class="col-md-5 control-label bold">
														Port.Seq </label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="PortSequence{{trIndex}}" ng-model="row.portSequence"
															name="PortSequence" ng-disabled="true" />
													</div>
												</div>

												<div class="col-sm-2 padding-top-5" ng-if="row.isDepartment">
													<label class="col-md-5 control-label bold">
														Department </label>
													<div class="col-md-7">
														<selectivity list="departmentList"
															property="row.departmentCode"
															id="departmentCode{{trIndex}}" disabled="true"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5" ng-if="row.isAgent">
													<label class="col-md-5 control-label bold"> Agent </label>
													<div class="col-md-7">
														<selectivity list="agentList" property="row.agentCode"
															id="agentCode{{trIndex}}" disabled="true"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5" ng-if="row.isLocation">
													<label class="col-md-5 control-label bold">
														Location </label>
													<div class="col-md-7">
														<selectivity list="countryList" property="row.countryCode"
															id="countryCode{{trIndex}}" disabled="true"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isCustomer">
													<label class="col-md-5 control-label bold">
														Customer </label>
													<div class="col-md-7">
														<selectivity list="customerList"
															property="row.customerCode" id="customerCode{{trIndex}}"
															disabled="true"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isSupplier">
													<label class="col-md-5 control-label bold">
														Supplier </label>
													<div class="col-md-7">
														<selectivity list="supplierList"
															property="row.supplierCode" id="supplierCode{{trIndex}}"
															disabled="true"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isDesignation">
													<label class="col-md-5 control-label bold">
														Designation </label>
													<div class="col-md-7">
														<selectivity list="designationList"
															property="row.designationCode"
															id="designationCode{{trIndex}}" disabled="true"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isCostCenter">
													<label class="col-md-5 control-label bold"> CostCtr

													</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="CostCenter{{trIndex}}" ng-model="row.costCenter"
															name="CostCenter" ng-disabled="true" />
													</div>
												</div>
												<!--  commented for inter-company transaction -->
												<!-- <div class="col-sm-2 padding-top-5" ng-if="row.isCompany">
											<label class="col-md-5 control-label"> Company

											</label>
											<div class="col-md-7">
										             <selectivity list="companyList" property="row.companyCode" id="companyCode{{trIndex}}"></selectivity>
										     </div>
										</div> -->
												<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityGO">
													<label class="col-md-5 control-label bold">Qty(MT)GO</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="QuantityGO{{trIndex}}" ng-model="row.quantityGO"
															name="QuantityGO" ng-disabled="true" />
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityFO">
													<label class="col-md-5 control-label bold">Qty(MT)FO</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="QuantityFO{{trIndex}}" ng-model="row.quantityFO"
															name="QuantityFO" ng-disabled="true" />
													</div>
												</div>
											</div>
										</td>
									</tr>
								</tbody>
							</table>
							<div class="col-sm-12 col-md-12 col-lg-12">
								<div class="col-md-8 col-md-offset-4">
									<fieldset>
										<div class="form-group">
											<label class="col-md-4 control-label"></label>
											<div class="col-md-2 text-center"><small>AED</small></div>
											<div class="col-md-2 text-center"><small>TC</small></div>
											<div class="col-md-2 text-center"><small>BC</small></div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label">Sub Total</label>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="subTotalLocalAmount" readonly placeholder="0.00">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="subTotalTCAmount" readonly placeholder="0.00">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="subTotalBCAmount" readonly placeholder="0.00">
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label">Tax Total</label>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="taxTotalLocalAmount" readonly placeholder="0.00">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="taxTotalTCAmount" readonly placeholder="0.00">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="taxTotalBCAmount" readonly placeholder="0.00">
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label bold">Grand Total</label>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="grandTotalLocalAmount" readonly placeholder="0.00">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="totalTCAmount" readonly placeholder="0.00">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right" ng-model="totalBCAmount" readonly placeholder="0.00">
											</div>
										</div>
									</fieldset>
								</div>
							</div>
							<div class="row">
								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class="content">
										<div class="form-actions">
											<div class="row">
												<div class="col-md-12">
												
												

													<button class="btn btn-danger" class="btn btn-success"
														ng-if="purchaseTable==false" ng-click="cancel()">
														<i class="fa fa-close"></i> Cancel
													</button>
													
					                                 <button class="btn btn-success"
														ng-if="purchaseTable==false"
														ng-click="printPurchaseInvoice(purchaseInvoiceData.puchaseInvoiceNo)">
														<i class="fa fa-save"></i> Print
													</button>
													
													<button class="btn btn-danger" ng-if="purchaseTable==true"
														ng-click="cancel1()">
														<i class="fa fa-close"></i> Cancel
													</button>
													
													
													
													
													 
            
          			
												</div>
											</div>
										</div>
										<!-- /form-actions -->
									</div>
								</div>
							</div>
						</div>
						<!-- /table-responsive -->
					</form>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="content">
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
										<!-- 	<button ng-model="add" class="btn btn-success" ng-if="!edit"
												class="btn btn-success"
												data-ng-click="savePIN(purchaseInvoiceData)">
												<i class="fa fa-save"></i> Save
											</button> -->

											<button class="btn btn-success"  type="button"	ng-if="approvChk==false"					
 											  data-ng-click="pendingApprove(purchaseInvoiceData.puchaseInvoiceNo)"> 
												<i class="fa fa-save"></i> Approve
											</button>
											
											
											<button class="btn btn-danger" type="reset"
												class="btn btn-success" ng-click="cancel()" ng-if="userId == 'E108' || userId == 'E956' || userId == 'E1001' || userId == 'E1187' || userId == 'E1252'">
												<i class="fa fa-close"></i> Cancel
											</button>
											
											<button class="btn btn-danger" type="reset"
												class="btn btn-success" ng-click="cancelNoAccessUser()" ng-if="userId != 'E108' && userId != 'E956' && userId != 'E1001' && userId != 'E1187' && userId != 'E1252'">
												<i class="fa fa-close"></i> Cancel
											</button>
											
										</div>
									</div>
								</div>
								<!-- /form-actions -->
							</div>
						</div>
					</div>
				</div>
				<!-- /panel-body -->
			</div>
			<!-- /panel-default -->
		</div>
	</div>
</div>


	<script type="text/ng-template" id="PurchaseapprovalNew">  
 
<div class="wrapper-md" style="height:168px;">
  <div class="panel-body padding-0">
    <div class="row">
	<legend>Invoice Date </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Date<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			<ng-bs3-datepicker date-format="DD/MM/YYYY" ng-model="purchaseInvoiceData.approveDate" 
		        			property="purchaseInvoiceData.approveDate" id="approvedDate"  />
		</div>   
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" id="approveBtn" ng-click="confirmDialog()">OK</button>
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
          </div>
        </div>
       </div>
  </div>
 </div>




  </script>