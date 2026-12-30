<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="purchaseInvoiceForm" class="form-horizontal" novalidate
						method="post">
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity ng-if="edit" disabled="edit" list="companyList"
												ng-model="purchaseInvoiceData.company"
												property="purchaseInvoiceData.company" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="purchaseInvoiceForm"></selectivity>
										</div>
										<div class="col-md-7">
											<selectivity ng-if="!edit" list="companyList"
												ng-model="purchaseInvoiceData.company"
												property="purchaseInvoiceData.company" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="purchaseInvoiceForm"></selectivity>
										</div>
									</div>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">Invoice
											Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<ng-bs3-datepicker
												data-ng-model="purchaseInvoiceData.puchaseInvoiceDate"
												id="puchaseInvoiceDate" name="puchaseInvoiceDate"
												form-name="purchaseInvoiceForm"
												data-ng-change="checkDatesCL(purchaseInvoiceData.puchaseInvoiceDate)"
												friendly-name="PurchaseInvoice Date" validation="required" />
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label"> Supplier <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="supplierList"
												property="purchaseInvoiceData.supplier"
												ng-model="purchaseInvoiceData.supplier" id="supplier_id"
												name="supplier_id" object="supplier" validation="required"
												friendly-name="supplier" form-name="purchaseInvoiceForm"></selectivity>
										</div>
									</div>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">Description</label>
										<span
											style="color: red;">*</span>
										<div class="col-md-7">
											<textarea rows="2" cols="4"
												class="form-control resize-vertical" name="Description"
												ng-model="purchaseInvoiceData.description"  validation="required" friendly-name="description" form-name="purchaseInvoiceForm">
           									</textarea>
										</div>
									</div>
									<div class="form-group">
										<label class="control-label col-md-5">To be reflected in MSA</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="purchaseInvoiceData.msaFlag">
											<i></i>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<fieldset>
									<div class="form-group">
										<label class="col-md-5 control-label"> Party Invoice
											No <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												ng-model="purchaseInvoiceData.partyInvoiceNo"
												name="Party Invoice No" validation="required"
												friendly-name="Party Invoice No"
												ng-blur="checkPartyInv(purchaseInvoiceData.partyInvoiceNo)">
										</div>
									</div>
									<div class="form-group">
										<label for="inputPassword" class="control-label col-md-5">Party
											Invoice Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<div class="input-group input-append date">
												<input type="text" class="form-control input-sm"
													placeholder="dd/mm/yyyy"
													ng-model="purchaseInvoiceData.partyInvoiceDate"
													name="Party Invoice Date" id="party_invoice_date"
													validation="required" friendly-name="Party Invoice Date">
												<span class="input-group-addon add-on"> <span
													class="glyphicon glyphicon-calendar"></span>
												</span>
											</div>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label"> Currency <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7" >
											<!-- <input type="text" class="form-control input-sm" readonly ng-model="purchaseInvoiceData.currency"
												name="Currency" validation="required" friendly-name="Currency"> -->
											<selectivity list="currencyList"
												property="purchaseInvoiceData.currency" name="Currency"
												id="currency" object="currency" validation="required"
												friendly-name="Currency" form-name="purchaseInvoiceForm"
												ng-model="purchaseInvoiceData.currency"
												disabled="isCurrencyBlocked"></selectivity>
										</div>
										
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label"> TC Amount <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm text-right"
												ng-model="purchaseInvoiceData.tcAmount" name="TC Amount"
												ng-keyup="$event.keyCode !== 9 && amountLocalCalculation(purchaseInvoiceData.tcAmount)" 
												step="0.001" friendly-name="TC Amount" format-number/>
										</div>
									</div>

                                   <div class="form-group">
										<label class="col-md-5 control-label"> Local Amount (AED)<span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm text-right"
												ng-model="purchaseInvoiceData.localAmount" name="Local Amount" disabled="true"
												step="0.001" friendly-name="Local Amount" format-number/>
										</div>
									</div>
                                   <div class="form-group">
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
									
									
									<div class="col-sm-12 col-md-12 col-lg-12c" ng-if = "purchaseInvoiceData.claimid == 'NO' || purchaseInvoiceData.claimid == null || purchaseInvoiceData.claimid == '' || purchaseInvoiceData.claimid == undefined">
										<div class=""
											ng-repeat="(tIndex, filelist) in purchaseInvoiceData.fileList">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} )
												<a href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(purchaseInvoiceData.fileList,filelist.filename,tIndex)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>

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

											<div ng-if="purchaseInvoiceData.agentCorrectionId=='' || purchaseInvoiceData.agentCorrectionId=='0'">
												<button class="btn btn-default input-sm" type="button"
													ng-click="deleteuploadfiles(purchaseInvoiceData.fileList,filelist.filename,tIndex)"
													data-toggle="tooltip" title="Delete file">
													<i class="fa fa-trash"></i>
												</button>
											</div>

										</div>
									</div>
									
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
								<div class="form-group">
									<label class="col-md-5 control-label"> Purchase Order
										No </label>
									<div class="col-md-7">
										<!-- <select class="form-control input-sm" name="Purchase No" ng-model="purchaseInvoiceData.purchaseOrderNo"
											data-ng-options="r.purchaseOrderNo as r.purchaseOrderNo for r in purchaseOrderList" ng-change="getPurchaseCur(purchaseInvoiceData.purchaseOrderNo)">
												<option value="" selected="selected">--Select--</option>
											</select> -->

										<selectivity list="purchaseOrderList"
											property="purchaseInvoiceData.purchaseOrderNo"
											ng-model="purchaseInvoiceData.purchaseOrderNo"
											id="purchaseOrderNo" object="purchaseOrder"></selectivity>

									</div>
								</div>
								<div class="form-group" ng-if="!purchaseInvoiceData.isDueDate">
									<label for="inputPassword" class="control-label col-md-5">Due
										Date <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<div class="input-group input-append date">
											<input type="text" class="form-control input-sm"
												name="Due Date" placeholder="dd/mm/yyyy" id="txtDueDate"
												ng-model="purchaseInvoiceData.dueDate" validation="required"
												friendly-name="Due Date"> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
								<!-- <div class="form-group" ng-if="!purchaseInvoiceData.isDueDate && checkDueDate!=true">
             							<label for="inputPassword" class="control-label col-md-5">Due Date
             							</label>
            								<div class="col-md-7">
             									<div class="input-group input-append date">
                									<input type="text" class="form-control input-sm" name="Due Date"
                									placeholder="dd/mm/yyyy" id="txtDueDate"
                									ng-model="purchaseInvoiceData.dueDate" friendly-name="Due Date" >
                									<span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
		                     				     </div>
            								</div>
           							</div> -->

								<!--     	<div class="form-group" ng-if="!purchaseInvoiceData.isDueDate">
             							<label for="inputPassword" class="control-label col-md-5">Due Date
             							<span style="color: red;">*</span></label>
            								<div class="col-md-7">
            								<div class="input-group input-append date" >
            								<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy"
                									 ng-model="purchaseInvoiceData.dueDate" name="Due Date" id="txtDueDate"
                									>
            								
			        			  	<input type="text" class="form-control input-sm" name="Due Date" id="txtDueDate"
			        			  	ng-model="purchaseInvoiceData.dueDate" placeholder='dd/mm/yyyy' />
			         				 <span class="input-group-addon add-on">
			         			  		<span class="glyphicon glyphicon-calendar"></span>
			         			 	</span>
			       				</div>
            								            								
             									<div class="input-group input-append date" id="du_date">
                									<input type="text" class="form-control input-sm" name="Due Date"
                									placeholder="dd/mm/yyyy" id="due_date"
                									ng-model="purchaseInvoiceData.dueDate" validation="required" friendly-name="Due Date" >
                									<span class="input-group-addon add-on">
                        								<span class="glyphicon glyphicon-calendar"></span>
                    								 </span>
		                     				     </div>
            								</div>
           							</div> -->
								<div class="form-group">
									<label class="col-md-5 control-label"> Exchange Rate <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											ng-model="purchaseInvoiceData.exchangeRate"
											ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"
											name="Exchange Rate" validation="required"
											friendly-name="Exchange Rate"
											ng-blur="exchageratehdr(purchaseInvoiceData.exchangeRate)">
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-5 control-label"> BC
										Amount({{companyCurrency}}) <span style="color: red;">*</span>
									</label>
									<div class="col-md-7">
										<input type="text" class="form-control input-sm text-right"
											ng-model="purchaseInvoiceData.bcAmount" name="Amount"
											ng-keyup="$event.keyCode !== 9 && amountCalculation(purchaseInvoiceData.bcAmount)"
											step="0.001" friendly-name="BC Amount" format-number/>
									</div>
								</div>

								<div class="col-sm-12 col-md-12 col-lg-12">
									<div class=""
										ng-repeat="(tIndex, filelist) in purchaseInvoiceData.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.invoiceno!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.invoiceno==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>

									</div>
								</div>
								
								<!-- Is Trade Transaction 
								<div class="form-group">
										<label class="control-label col-md-5 ">Is Trade Transaction</label>
										<div class="col-md-7">
											<input type="checkbox" class="checkbox style-0"
												checked="checked" name="ttl" ng-model="purchaseInvoiceData.tradeflag">
											<i></i>
										</div>
									</div>
								-->

							</div>
							<div
								class="padding-right-15 padding-bottom-5 pull-right padding-top-10">
								<button ng-click="showMultiDueDateDialog(isMultiDueDate)"
									class="btn btn-sm btn-info bold" tooltip="Multi Due Date"
									type="button" ng-hide="isView">Multi Due Date</button>
							</div>
						</div>
						<div class="table-responsive clear" style="overflow-x:auto;">
							<table class="table table-striped b-t b-light">
								<thead>
									<tr>
										<th colspan=1 class="width_1"></th>
										<th colspan=1 class="width_1 text-center">SI.No</th>
										<th colspan=1 class="width_11 text-center">Company<span
											style="color: red;">*</span></th>
										<th colspan=1 class="width_11 text-center">Account Name<span
											style="color: red;">*</span></th>
										<th colspan=1 class="width_10 text-center">Sub Account
											Code</th>
										<th colspan=1 class="width_8 text-center">Short Details<span
											style="color: red;">*</span></th>
										<th colspan=1 class=" width_7 text-center">Currency<span
											style="color: red;">*</span></th>
										<th colspan=1 class=" width_6 text-center">Rate<span
											style="color: red;">*</span></th>
										<th colspan=1 class=" width_8 text-center">Vat %</th>
										<th colspan=1 class="width_8 text-center">Local Amt(AED)<span
											style="color: red;"></span></th>
										<th colspan=1 class="width_8 text-center">TC Amt<span
											style="color: red;">*</span></th>
										<th colspan=1 class="width_8 text-center">BC Amt
											({{companyCurrency}})<span style="color: red;">*</span>
										</th>
										<th colspan=1 class="width_8 text-center">Vat TC</th>
										<th colspan=1 class="width_8 text-center">Vat BC</th>
									</tr>
								</thead>
								<tbody
									ng-repeat="(trIndex, row) in purchaseInvoiceData.purchaseInvoiceDetail"
									ng-controller="purinvtableCtrl">
									<tr>
										<td><label class="i-checks m-b-none"> <input
												type="checkbox" ng-model="row.select"><i></i></label></td>
										<td><label class="m-b-none" ng-model="row.siNo">{{row.siNo}}</label></td>

										<!-- <td>
										<selectivity list="subGrpList" property="row.subGrpCode" id="subGroupCode{{trIndex}}" object="subGroup"></selectivity>
									</td> -->
										<td><selectivity list="companyList"
												property="row.companyCode" id="companyCode{{trIndex}}"
												ng-model="row.companyCode" name="companyCode{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Company)'}}"
												form-name="purchaseInvoiceForm"></selectivity></td>

										<td><selectivity list="accountList"
												property="row.accountHeadCode"
												id="accountHeadCode{{trIndex}}" object="account"
												ng-model="row.accountHeadCode"
												name="accountHeadCode{{trIndex}}" validation="required"
												friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
												form-name="purchaseInvoiceForm"></selectivity></td>
										<td>
											<div class="col-xs-12" ng-if="!row.isSubAccountCode">
												<selectivity list="row.subAccountCodeList"
													property="row.subAccountCode"
													id="txtSubAccountCode{{trIndex}}"
													ng-model="row.subAccountCode"
													name="txtSubAccountCode{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}"
													form-name="purchaseInvoiceForm"
													disabled="!row.isSubAccountCode"> </selectivity>
											</div>
											<div class="col-xs-12" ng-if="row.isSubAccountCode">
												<selectivity list="row.subAccountCodeList"
													property="row.subAccountCode"
													id="txtSubAccountCode{{trIndex}}"
													ng-model="row.subAccountCode" 
													name="txtSubAccountCode{{trIndex}}" validation="required"
													friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}"
													form-name="purchaseInvoiceForm"> </selectivity>
											</div>
										</td>

										<td>
											<div class="row">
												<div class="col-xs-12">
													<textarea data-ng-model="row.shortDetail"
														id="shortDetails{{trIndex}}" name="shortDetail"
														class="form-control custom-scroll width_100 textareath" validation="required"
														rows="2" maxlength="200" friendly-name="{{ 'Row' + $index + '(Short Detail)'}}" form-name="purchaseInvoiceForm">
			                                       </textarea>
<!-- 													<input type="text" class="form-control input-sm" -->
<!-- 														id="shortDetails{{trIndex}}" ng-model="row.shortDetail" -->
<!-- 														name="shortDetail" validation="required" -->
<!-- 														friendly-name="{{ 'Row' + $index + '(Short Detail)'}}"> -->
												</div>
											</div>
										</td>
										<td>
										<div class="row">
												<div class="row" ng-if="((row.companyCode=='C0001' && row.subAccountCode!='VSUN0001') || (row.companyCode=='C0028' && row.subAccountCode!='VGFS0002' && row.subAccountCode!='VGLO0005' && row.subAccountCode!='VSIM0012')) && (!row.isCurrencyBlocked && row.isSubAccountCode==true && row.subAccountCode.startsWith('V')  )">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm" disabled="true"></selectivity>
												</div>
												<div class="row" ng-if="(row.companyCode=='C0029' || row.companyCode=='C0031' || row.companyCode=='C0032')|| (row.isCurrencyBlocked ) || (((row.companyCode!='C0001' || row.companyCode!='C0028') || row.isCurrencyBlocked ) && (row.isSubAccountCode==false||row.isSubAccountCode==true) && (!row.subAccountCode.startsWith('V') || row.isCurrencyBlocked))">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm"></selectivity>
												</div>
												<div class="row" ng-if="(row.companyCode=='C0028' && row.subAccountCode=='VGFS0002') || (row.companyCode=='C0028' && row.subAccountCode=='VGLO0005') || (row.companyCode=='C0028' && row.subAccountCode=='VSIM0012') || (row.companyCode=='C0001' && row.subAccountCode=='VSUN0001')">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm"></selectivity>
												</div>
												
											</div> <!-- <div class="row">
												<div class="col-xs-12" ng-if="row.isCurrencyBlocked">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm"
														disabled="row.isCurrencyBlocked"></selectivity>
												</div>
												 <div class="col-xs-12" ng-if="row.isCurrencyBlocked||row.isSubAccountCode==true&&row.companyCode=='C0029'">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm" ></selectivity>
												</div> 
											
												 <div class="col-xs-12" ng-if="row.isCurrencyBlocked">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm" ></selectivity>
												</div> 
												
												
												<div class="col-xs-12" ng-if="!row.isCurrencyBlocked&&row.isSubAccountCode==true&&row.companyCode=='C0001'&&row.subAccountCode.startsWith('V') ||!row.isCurrencyBlocked&&row.isSubAccountCode==true&&row.companyCode=='C0028'&&row.subAccountCode.startsWith('V')">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm" disabled="true"></selectivity>
												</div>
												
												<div class="col-xs-12" ng-if="!row.isCurrencyBlocked&&row.isSubAccountCode==true&&row.companyCode=='C0001'&&!row.subAccountCode.startsWith('V') ||!row.isCurrencyBlocked&&row.isSubAccountCode==true&&row.companyCode=='C0028'&&!row.subAccountCode.startsWith('V')">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm" ></selectivity>
												</div>
												
												<div class="col-xs-12" ng-if="!row.isCurrencyBlocked&&row.isSubAccountCode!=true&&row.companyCode!='C0001'&&!row.subAccountCode.startsWith('V') ||!row.isCurrencyBlocked&&row.isSubAccountCode!=true&&row.companyCode!='C0028'&&!row.subAccountCode.startsWith('V')">
													<selectivity list="currencyList" property="row.currency"
														id="currency{{trIndex}}" object="currency"
														name="currency{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Currency)'}}"
														ng-model="row.currency" property="row.currency"
														form-name="purchaseInvoiceForm" ></selectivity>
												</div>

											</div> -->
										</td>

										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														id="exchangeRate{{trIndex}}" ng-model="row.exchangeRate"
														ng-blur="amountCalculationexchange(row.exchangeRate,trIndex,row)"
														ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"
														name="exchangeRate{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}">

													<input type="hidden"
														class="form-control input-sm text-right"
														id="txtFromCurrency{{trIndex}}"
														ng-model="row.fromCurrency"
														name="From Currency{{trIndex}}"
														ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" readonly /> <input
														type="hidden" class="form-control input-sm text-right"
														id="txtToCurrency{{trIndex}}" ng-model="row.toCurrency"
														name="To Currency{{trIndex}}"
														ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" readonly />
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12">
													<select class="form-control input-sm" string-model
														ng-model="row.vatOption"
														ng-change="calculateVatTax(row.vatOption,trIndex)">
														<option value="0">0%</option>
														<option value="5">5%</option>
														<option value="OOS">Out of Scope</option>
														<option value=""></option>
													</select>
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														id="localAmount{{trIndex}}" ng-model="row.localAmt"
														name="localAmount{{trIndex}}" disabled= "true"
														step="0.001"
														 format-number/>
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														id="tcAmount{{trIndex}}" ng-model="row.tcAmount"
														name="tcAmount{{trIndex}}"
														ng-keyup="$event.keyCode !== 9 && amountCalculationTCTable(row.tcAmount,trIndex,row)"
														step="0.001"
														friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" format-number/>
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														id="bcAmount{{trIndex}}" ng-model="row.bcAmount"
														name="bcAmount{{trIndex}}"
														ng-keyup="$event.keyCode !== 9 && amountCalculationBCTable(row.bcAmount,trIndex,row)"
														step="0.001"
														friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" format-number/>
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text"
														class="form-control input-sm text-right"
														id="VAT AED Amount{{trIndex}}"
														ng-model="row.vatTaxAmount" name="VAT AED Amount"
														ng-change="changeTCAmount(row.vatTaxAmount,trIndex)"
														ng-blur="blurVatTC(row.vatTaxAmount,trIndex)"
														disabled />
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text"
														class="form-control input-sm text-right"
														id="VAT BC Amount{{trIndex}}"
														ng-model="row.vatTaxBcAmount" name="VAT BC Amount"
														ng-change="changeBCAmount(row.vatTaxBcAmount,trIndex)"
														ng-blur="blurVatBC(row.vatTaxBcAmount,trIndex)"
														disabled />
												</div>
											</div>
										</td>

									</tr>

									<tr>
										<td colspan="14">
											<div class="col-sm-12 padding-0">
												<!-- Attributes list -->
												<!-- <div class="col-sm-3" >
							        	<label class="col-md-5 control-label"> Attriutes </label>
							        	</div> -->
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isVoyage && !row.isVoyageMan">
													<label class="col-md-4 control-label"> Voyage </label>
													<div class="col-md-8">
														<selectivity list="voyageList" property="row.voyageCode"
															id="voyageCode{{trIndex}}"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isVoyage && row.isVoyageMan">
													<label class="col-md-4 control-label"> Voyage </label>
													<div class="col-md-8">
														<selectivity list="voyageList" property="row.voyageCode"
															id="voyageCode{{trIndex}}" ng-model="row.voyageCode"
															validation="required" name="txtSubAccountCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Voyage)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>


												</div>
												<div class="col-sm-3 padding-top-5"
													ng-if="row.isVessel && !row.isVesselMan">
													<label class="col-md-5 control-label"> Vessel </label>
													<div class="col-md-7">
														<selectivity list="vesselList" property="row.vesselCode"
															id="vesselCode{{trIndex}}"></selectivity>
													</div>
												</div>
												<div class="col-sm-3 padding-top-5"
													ng-if="row.isVessel && row.isVesselMan">
													<label class="col-md-5 control-label"> Vessel </label>
													<div class="col-md-7">
														<selectivity list="vesselList" property="row.vesselCode"
															id="vesselCode{{trIndex}}" ng-model="row.vesselCode"
															validation="required" name="vesselCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Vessel)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>
												<div class="col-sm-3 padding-top-5"
													ng-if="row.isService && !row.isServiceMan">
													<label class="col-md-5 control-label"> Service </label>
													<div class="col-md-7">
														<selectivity list="sectorList" property="row.sectorCode"
															id="sectorCode{{trIndex}}"></selectivity>
													</div>
												</div>
												<div class="col-sm-3 padding-top-5"
													ng-if="row.isService && row.isServiceMan">
													<label class="col-md-5 control-label"> Service </label>
													<div class="col-md-7">
														<selectivity list="sectorList" property="row.sectorCode"
															id="sectorCode{{trIndex}}" ng-model="row.sectorCode"
															validation="required" name="sectorCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Service)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>
												
<!-- 						<  added - Jv Type as attribute > -->

										<div class="col-sm-2 padding-top-5"
											ng-if="row.isJvType && !row.isJvTypeMan">
											<label class="col-md-4 control-label"> JV Type </label>
											<div class="col-md-8">
												<selectivity list="jvtypeList" property="row.jvType"
													id="jvType{{trIndex}}"></selectivity>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5"
											ng-if="row.isJvType && row.isJvTypeMan">
											<label class="col-md-4 control-label"> JV Type </label>
											<div class="col-md-8">
												<selectivity list="jvtypeList" property="row.jvType"
													id="jvType{{trIndex}}" ng-model="row.jvType"
													validation="required" name="jvType{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Jv Type)'}}"
													form-name="cashbankpaymentForm"> </selectivity>
											</div>
										</div>

<!--                            END             <  added - Jv Type as attribute > -->
												
												
												
												
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isEmployee && !row.isEmployeeMan">
													<label class="col-md-5 control-label"> Employee </label>
													<div class="col-md-7">
														<selectivity list="employeeList"
															property="row.employeeCode" id="employeeCode{{trIndex}}"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isEmployee && row.isEmployeeMan">
													<label class="col-md-5 control-label"> Employee </label>
													<div class="col-md-7">
														<selectivity list="employeeList" property="row.isEmployee"
															id="employeeCode{{trIndex}}" ng-model="row.employeeCode"
															validation="required" name="employeeCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Employee)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isPort && !row.isPortMan">
													<label class="col-md-5 control-label"> Port </label>
													<div class="col-md-7">
														<selectivity list="portList" property="row.portCode"
															id="portCode{{trIndex}}"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isPort && row.isPortMan">
													<label class="col-md-5 control-label"> Port </label>
													<div class="col-md-7">
														<selectivity list="portList" property="row.portCode"
															id="portCode{{trIndex}}" ng-model="row.portCode"
															validation="required" name="portCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Port)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isPortSequence && !row.isPortSequenceMan">
													<label class="col-md-5 control-label"> Port.Seq </label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="PortSequence{{trIndex}}" ng-model="row.portSequence"
															name="PortSequence" />
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isPortSequence && row.isPortSequenceMan">
													<label class="col-md-5 control-label"> Port.Seq </label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="PortSequence{{trIndex}}" ng-model="row.portSequence"
															name="PortSequence" validation="required"
															friendly-name="{{ 'Row' + $index + '(Port Seq)'}}" />
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isDepartment && !row.isDepartmentMan">
													<label class="col-md-5 control-label"> Department </label>
													<div class="col-md-7">
														<selectivity list="departmentList"
															property="row.departmentCode"
															id="departmentCode{{trIndex}}"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isDepartment && row.isDepartmentMan">
													<label class="col-md-5 control-label"> Department </label>
													<div class="col-md-7">
														<selectivity list="departmentList"
															property="row.departmentCode"
															id="departmentCode{{trIndex}}"
															ng-model="row.departmentCode" validation="required"
															name="departmentCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Department)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isAgent && !row.isAgentMan">
													<label class="col-md-5 control-label"> Agent </label>
													<div class="col-md-7">
														<selectivity list="agentList" property="row.agentCode"
															id="agentCode{{trIndex}}"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isAgent && row.isAgentMan">
													<label class="col-md-5 control-label"> Agent </label>
													<div class="col-md-7">
														<selectivity list="agentList" property="row.agentCode"
															id="agentCode{{trIndex}}" ng-model="row.agentCode"
															validation="required" name="agentCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Agent)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isLocation && !row.isLocationMan">
													<label class="col-md-5 control-label"> Location </label>
													<div class="col-md-7">
														<selectivity list="countryList" property="row.countryCode"
															id="countryCode{{trIndex}}"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isLocation && row.isLocationMan">
													<label class="col-md-5 control-label"> Location </label>
													<div class="col-md-7">
														<selectivity list="countryList" property="row.countryCode"
															id="countryCode{{trIndex}}" ng-model="row.countryCode"
															validation="required" name="countryCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Location)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isCustomer && !row.isCustomerMan">
													<label class="col-md-5 control-label"> Customer </label>
													<div class="col-md-7">
														<selectivity list="customerList"
															property="row.customerCode" id="customerCode{{trIndex}}"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isCustomer && row.isCustomerMan">
													<label class="col-md-5 control-label"> Customer </label>
													<div class="col-md-7">
														<selectivity list="customerList"
															property="row.customerCode" id="customerCode{{trIndex}}"
															ng-model="row.customerCode" validation="required"
															name="customerCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Customer)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isSupplier && !row.isSupplierMan">
													<label class="col-md-5 control-label"> Supplier </label>
													<div class="col-md-7">
														<selectivity list="supplierList"
															property="row.supplierCode" id="supplierCode{{trIndex}}"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isSupplier && row.isSupplierMan">
													<label class="col-md-5 control-label"> Supplier </label>
													<div class="col-md-7">
														<selectivity list="supplierList"
															property="row.supplierCode" id="supplierCode{{trIndex}}"
															ng-model="row.supplierCode" validation="required"
															name="supplierCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Supplier)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isDesignation && !row.isDesignationMan">
													<label class="col-md-5 control-label"> Designation

													</label>
													<div class="col-md-7">
														<selectivity list="designationList"
															property="row.designationCode"
															id="designationCode{{trIndex}}"></selectivity>
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isDesignation && row.isDesignationMan">
													<label class="col-md-5 control-label"> Designation

													</label>
													<div class="col-md-7">
														<selectivity list="designationList"
															property="row.designationCode"
															id="designationCode{{trIndex}}"
															ng-model="row.designationCode" validation="required"
															name="designationCode{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Designation)'}}"
															form-name="purchaseInvoiceForm"> </selectivity>
													</div>
												</div>


												<div class="col-sm-2 padding-top-5"
													ng-if="row.isCostCenter && !row.isCostCenterMan">
													<label class="col-md-5 control-label"> CostCtr </label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="CostCenter{{trIndex}}" ng-model="row.costCenter"
															name="CostCenter{{trIndex}}" />
													</div>
												</div>

												<div class="col-sm-2 padding-top-5"
													ng-if="row.isCostCenter && row.isCostCenterMan">
													<label class="col-md-5 control-label"> CostCtr </label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="CostCenter{{trIndex}}" ng-model="row.costCenter"
															name="CostCenter{{trIndex}}"
															friendly-name="{{ 'Row' + $index + '(Designation)'}}" />
													</div>
												</div>
												<!--  commented for inter-company transaction -->
												<div class="col-sm-2 padding-top-5" ng-if="row.isAsset">
													<label class="col-md-5 control-label"> Asset </label>
													<div class="col-md-7">
														<selectivity list="row.assetList" property="row.assetCode"
															id="assetCode{{trIndex}}"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityGO">
													<label class="col-md-5 control-label">Qty(MT)GO</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="QuantityGO{{trIndex}}" ng-model="row.quantityGO"
															name="QuantityGO" />
													</div>
												</div>
												<div class="col-sm-2 padding-top-5" ng-if="row.isQuantityFO">
													<label class="col-md-5 control-label">Qty(MT)FO</label>
													<div class="col-md-7">
														<input type="text" class="form-control input-sm"
															id="QuantityFO{{trIndex}}" ng-model="row.quantityFO"
															name="QuantityFO" />
													</div>
												</div>

												<div class="col-sm-2 padding-top-5 padding-both-side-2"
													ng-if="row.isFromDate">
													<label class="col-md-3 control-label padding-both-side-1">Fm
														Dt</label>
													<div class="col-md-9 padding-both-side-5">
														<div class="input-group input-append date"
															id="fromDate{{trIndex}}">
															<input type="text" class="form-control input-sm"
																name="txtfromDate{{trIndex}}"
																id="txtfromDate{{trIndex}}" ng-model="row.fromDate"
																placeholder='dd/mm/yyyy' /> <span
																class="input-group-addon add-on"> <span
																class="glyphicon glyphicon-calendar"></span>
															</span>
														</div>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5 padding-both-side-2"
													ng-if="row.isToDate">
													<label class="col-md-3 control-label padding-both-side-1">To
														Dt</label>
													<div class="col-md-9 padding-both-side-5">
														<div class="input-group input-append date"
															id="toDate{{trIndex}}">
															<input type="text" class="form-control input-sm"
																name="txttoDate{{trIndex}}" id="txttoDate{{trIndex}}"
																ng-model="row.toDate" placeholder='dd/mm/yyyy' /> <span
																class="input-group-addon add-on"> <span
																class="glyphicon glyphicon-calendar"></span>
															</span>
														</div>
													</div>
												</div>
											</div>
										</td>
									</tr>
								</tbody>
							</table>
							<div class="padding-right-5">
								<div class="col-md-4">
									<button
										ng-click="addRow(purchaseInvoiceData.purchaseInvoiceDetail)"
										class="btn btn-sm btn-info" tooltip="Add Row" type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button
										ng-click="removeRow(purchaseInvoiceData.purchaseInvoiceDetail)"
										class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa  fa-trash-o"></i>
									</button>
								</div>
								</div>
								
								
						
						<div class="col-sm-12 col-md-12 col-lg-12">
								<div class="col-md-8 col-md-offset-4">
									<fieldset ng-disabled="viewDisable">
										<div class="form-group">
											<label class="col-md-4 control-label"></label>
											<div class="col-md-2 text-center"><small>AED</small></div>
											<div class="col-md-2 text-center"><small>TC</small></div>
											<div class="col-md-2 text-center"><small>BC</small></div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label">Sub Total </label>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="subTotalLocalAmount" readonly
													name="Local Sub Total" placeholder="0.0">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="subTotalTCAmount" readonly
													name="TC Sub Total" placeholder="0.0">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="subTotalBCAmount" readonly
													name="BC Sub Total" placeholder="0.0">
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label">Tax Total </label>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="taxTotalLocalAmount" readonly
													name="Local Tax Total" placeholder="0.0">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="taxTotalTCAmount" readonly
													name="TC Tax Total" placeholder="0.0">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="taxTotalBCAmount" readonly
													name="BC Tax Total" placeholder="0.0">
											</div>
										</div>
										<div class="form-group">
											<label class="col-md-4 control-label">Grand Total </label>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="grandTotalLocalAmount" readonly
													name="Local Grand Total" placeholder="0.0">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="totalTCAmount" readonly
													name="TC Grand Total" placeholder="0.0">
											</div>
											<div class="col-md-2">
												<input type="text" class="form-control input-sm text-right"
													ng-model="totalBCAmount" readonly
													name="BC Grand Total" placeholder="0.0">
											</div>
										</div>
									</fieldset>
								</div>
							</div>													
								
								
						</div>
						<!-- /table-responsive -->
					</form>
					
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-12">
							<div class="content">
								<div class="form-actions">
								
								
								
						
<!-- 										Operation Type selection -->
										
								
								
								
								
								
									<div class="row" id ="noramlDiv" >
										<div class="col-md-12">
											<button ng-model="add" class="btn btn-success"  
												class="btn btn-success" ng-click="saveDraftPIN(purchaseInvoiceData)">
												<i class="fa fa-save"></i> Save as Draft
											</button>
									<security:authorize access="hasRole('${form_code}_${print}')">
 										 <button class="btn btn-success"     						
 											  data-ng-click="savePIN(purchaseInvoiceData)"> 
												<i class="fa fa-save"></i> Save 
											</button>
										 </security:authorize>
									
											
											<button class="btn btn-danger" type="reset"
												class="btn btn-success" ng-click="cancel()">
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
									</div>



									<div class="row"  id ="oprDiv" >
										<div class="col-md-12">
											<button ng-model="add" class="btn btn-success"  
												class="btn btn-success" ng-click="saveDraftPIN(purchaseInvoiceData)">
												<i class="fa fa-save"></i> Save as Draft
											</button>
										
										<security:authorize access="hasRole('${form_code}_${print}')">
 										 <button class="btn btn-success"     						
 											  data-ng-click="savePIN(purchaseInvoiceData)"> 
												<i class="fa fa-save"></i> Save 
											</button>
										 </security:authorize>
 										
											
											<button class="btn btn-danger" type="reset"
												class="btn btn-success" ng-click="cancel()">
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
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

	
