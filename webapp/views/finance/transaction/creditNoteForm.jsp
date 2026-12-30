<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="creditNoteForm" class="form-horizontal" novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12">
								<div class="col-sm-4">

									<div class="form-group">
										<label class="col-md-5 control-label"> Company <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity ng-if="edit" disabled="edit" list="companyList"
												ng-model="creditnoteAcctData.companyCode"
												property="creditnoteAcctData.companyCode" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="creditNoteForm"></selectivity>
										</div>
										<div class="col-md-7">
											<selectivity ng-if="!edit" list="companyList"
												ng-model="creditnoteAcctData.companyCode"
												property="creditnoteAcctData.companyCode" id="company_id"
												object="company" name="company_id" validation="required"
												friendly-name="Company" form-name="creditNoteForm"></selectivity>
										</div>
									</div>

									<div class="form-group" ng-if="creditnoteAcctData.withOutInv=='N'">
										<label class="col-md-5 control-label">Invoice Number<span
											style="color: red;"> *</span></label>
										<div class="col-md-7 ">
											<selectivity list="invoiceNoList"
												property="creditnoteAcctData.invoiceNo"
												ng-model="creditnoteAcctData.invoiceNo" id="invoiceNo"
												name="invoiceNo" object="invoices" validation="required"
												friendly-name="Invoice" form-name="creditNoteForm"></selectivity>
										</div>
									</div>

									<div class="form-group " ng-if="creditnoteAcctData.withOutInv == 'N'">
										<label class="col-md-5 control-label">Currency<span
											style="color: red;"> *</span></label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												id="currencyCode" name="currencyCode"
												ng-model="creditnoteAcctData.currencyCode"
												validation="required" friendly-name="Currency" readonly />
										</div>
									</div>
									<div class="form-group" ng-if="creditnoteAcctData.withOutInv == 'Y'">
										<label class="col-md-5 control-label">Currency<span
											style="color: red;"> *</span></label>
										<div class="col-md-7">
											<selectivity list="CurrencyList" 
												property="creditnoteAcctData.currencyCode"
												id="currencyCode" object="currency" name="currency" 
												ng-model="creditnoteAcctData.currencyCode" 
												validation="required" friendly-name="Currency"
												form-name="creditNoteForm"></selectivity>
										</div>
									</div>
								</div>
								<div class="col-sm-4">
									<div class="form-group">
										<label class="col-md-5 control-label">Credit Note Date<span
											style="color: red;"> *</span></label>
										<div class="col-md-7">
											<!-- 					<div class="input-group input-append date" id="cn_date" > -->
											<!-- 						<input type="text" class="form-control input-sm" placeholder="dd/mm/yyyy" validation="required" friendly-name="Credit Note Date"  -->
											<!-- 								ng-model="creditnoteAcctData.creditNoteDate" name="Date" id="creditNoteDate"> -->
											<!--  									 <span class="input-group-addon add-on"> -->
											<!--                   								<span class="glyphicon glyphicon-calendar"></span> -->
											<!--        								 </span> -->
											<!-- 				     </div> -->
											<ng-bs3-datepicker
												data-ng-model="creditnoteAcctData.creditNoteDate"
												id="creditNoteDate" name="creditNoteDate"
												form-name="creditNoteForm"
												data-ng-change="checkDatesCL(creditnoteAcctData.creditNoteDate)"
												friendly-name="CreditNote Date" validation="required" />
										</div>
									</div>

									<div class="form-group" ng-if="creditnoteAcctData.withOutInv=='N'">
										<label class="col-md-5 control-label">Invoice Date</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												id="invoiceDate" name="invoiceDate" validation="required"
												friendly-name="Invoice Date"
												ng-model="creditnoteAcctData.invoiceDate" ng-disabled="true" />
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label text-right">Exchange
											Rate<span style="color: red;"> *</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm text-right"
												id="exgRate" name="exgRate" validation="required"
												friendly-name="Exchange Rate"
												ng-model="creditnoteAcctData.exchangeRate" ng-disabled="true"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
										</div>
									</div>

								</div>
								<div class="col-sm-4">
									<div class="form-group ">
										<label class="col-md-5 control-label">Payer <span
											style="color: red;"> *</span></label>
										<div class="col-md-7">
											<selectivity list="acctHeadList"
												property="creditnoteAcctData.accountName"
												id="cmbAccountName" object="accounts" name="accounts"
												ng-model="creditnoteAcctData.accountName"
												validation="required" friendly-name="Customer"
												form-name="creditNoteForm"></selectivity>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-5 control-label">Narration<span
											style="color: red;"> *</span></label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm"
												id="narration" name="narration" 
												ng-model="creditnoteAcctData.narration" validation="required" friendly-name="narration"
												 form-name="creditNoteForm" />
										</div>
									</div>
											
												<div class="form-group">
													<label class="col-md-5 control-label">Without Invoice</label>
													<div class="col-md-7">
														<div class="checkbox">
															<label class="i-checks"><input type="checkbox"
																name="withOutInv"
																ng-model="creditnoteAcctData.withOutInv"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>
															</label>
														</div>
													</div>
												</div>
												
										<div class="form-group">
										<label class="col-md-5 control-label">File Upload</label>
										<div class="col-md-7">
											<div class="input-group">
												<input type="file" class="form-control btn-primary"
													name="excelfile" ng-model="excelfile"
													onchange="angular.element(this).scope().uploadFile(this)" />

												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-disabled="creditnoteAcctData.addblock" ng-click="adduploadfiles()" data-toggle="tooltip"
														title="Add File">
														<i class="fa fa-plus"></i>
													</button>
												</span>
											</div>
										</div>
									</div>
									
									<div class="col-sm-12 col-md-12 col-lg-12">
									<div class=""
										ng-repeat="(tIndex, filelist) in creditnoteAcctData.files">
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
								</div>
							</div>
						</div>
						<div class="table-responsive clear">
							<table class="table table-striped b-t b-light">
								<thead>
									<tr>
										<th colspan=1 class="width_1"></th>
										<th colspan=1 class="width_13 text-center">Account Head<span
											style="color: red;"> *</span></th>
										<th colspan=1 class="width_10 text-center">Sub Account</th>
										<th colspan=1 class="width_10 text-center" >Narration<span
											style="color: red;"> *</span></th>
										<!-- <th colspan=1 class="width_13 text-center" ng-if="isView">Vat Code</th>
										<th colspan=1 class="width_10 text-center" ng-if="isView" >Vat Usd</th>
										<th colspan=1 class="width_10 text-center" ng-if="isView" >Vat Aed</th> -->
									<th colspan=1 class="width_10 text-center">Local Amt(AED)<span
											style="color: red;"> </span></th>
										<th colspan=1 class="width_10 text-center">TC Amt<span
											style="color: red;"> *</span></th>
										<th colspan=1 class=" width_10 text-center">BC
											Amt({{companyCurrency}})<span style="color: red;"> *</span>
										</th>
										<th colspan=1 class="width_1"></th>
									</tr>
								</thead>
								<tbody
									ng-repeat="(trIndex, row) in creditnoteAcctData.credittables"
									ng-controller="tableCtrl">
									<tr>
										<td><label class="i-checks m-b-none"> <input
												type="checkbox" ng-model="row.select"
												id="section{{trIndex}}"><i></i></label></td>
										<td>
											<div class="row">
												<div class="col-xs-12" ng-if="creditnoteAcctData.companyCode!='C0003'">
													<selectivity list="crdtlAcctHeadList"
														property="row.crdtlAccountHead"
														id="accountHeadCode{{trIndex}}" object="accHead"
														ng-model="row.crdtlAccountHead" 
														name="accountHeadCode{{trIndex}}" validation="required"
														friendly-name="{{ 'Row' + ($index+1) + '(Account Head)'}}"
														form-name="creditNoteForm"></selectivity>
												</div>
												
													<div class="col-xs-12" ng-if="creditnoteAcctData.companyCode=='C0003'">
													<selectivity list="crdtlAcctHeadList"
														property="row.crdtlAccountHead"
														id="accountHeadCode{{trIndex}}" object="accHead"
														ng-model="row.crdtlAccountHead" disabled="true"
														name="accountHeadCode{{trIndex}}" validation="required" disabled="true"
														friendly-name="{{ 'Row' + ($index+1) + '(Account Head)'}}"
														form-name="creditNoteForm"></selectivity>
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12" ng-if="!row.isSubAccountCode">
													<selectivity list="row.subAccountCodeList"
														ng-model="row.subAcctCode" property="row.subAcctCode"
														id="txtSubAccountCode{{$index}}"
														disabled="!row.isSubAccountCode"></selectivity>
												</div>
												<div class="col-xs-12" ng-if="row.isSubAccountCode">
													<selectivity list="row.subAccountCodeList"
														property="row.subAcctCode"
														id="txtSubAccountCode{{$index}}"
														form-name="creditNoteForm" ng-model="row.subAcctCode"
														name="{{ 'SubAccount' + $index }}" validation="required"
														friendly-name="{{ 'Row' + ($index+1) + '(Sub Account)'}}"></selectivity>
												</div>
											</div>
										</td>
										<td class="width_10">
											<div class="row">
												<div class="col-xs-12" ng-if="creditnoteAcctData.companyCode!='C0003'">
													<input type="text" class="form-control input-sm"
														name="narration" data-ng-model="row.narration"
														form-name="creditNoteForm" name="narration{{trIndex}}"
														validation="required"
														friendly-name="{{ 'Row' + ($index+1) + '(Narration)'}}" />
												</div>
												
													<div class="col-xs-12" ng-if="creditnoteAcctData.companyCode=='C0003'">
													<input type="text" class="form-control input-sm"
														name="narration" data-ng-model="row.narration"
														form-name="creditNoteForm" name="narration{{trIndex}}"
														validation="required"
														friendly-name="{{ 'Row' + ($index+1) + '(Narration)'}}" disabled="true" />
												</div>
											</div>
										</td>
										
										<!-- <td class="width_10" ng-if="isView">
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm"
														name="narration" data-ng-model="row.vatCode"
														form-name="creditNoteForm" name="narration{{trIndex}}"
														validation="required"
														friendly-name="{{ 'Row' + ($index+1) + '(Narration)'}}" />
												</div>
											</div>
										</td>
										<td class="width_10" ng-if="isView">
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm"
														name="narration" data-ng-model="row.vatUsd"
														form-name="creditNoteForm" name="narration{{trIndex}}"
														validation="required"
														friendly-name="{{ 'Row' + ($index+1) + '(Narration)'}}" />
												</div>
											</div>
										</td>
										<td class="width_10" ng-if="isView">
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm"
														name="narration" data-ng-model="row.vatAed"
														form-name="creditNoteForm" name="narration{{trIndex}}"
														validation="required"
														friendly-name="{{ 'Row' + ($index+1) + '(Narration)'}}" />
												</div>
											</div>
										</td> -->
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														name="localAmount" data-ng-model="row.localAmount" disabled="true"
														name="localAmount{{trIndex}}" form-name="creditNoteForm" />
												</div>
											</div>
										</td>
										
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														name="tcamount" data-ng-model="row.tcamount"
														ng-change="bcamountCalculation(row.tcamount,trIndex,row)"
														name="tcAmount{{trIndex}}" form-name="creditNoteForm"
														validation="pattern=/^[0-9-]+(\.[0-9-]{1,3})?$/:alt=TC Amount Should be 2 digit|required"
														friendly-name="{{ 'Row' + ($index+1) + '(TC Amount)'}}" />
												</div>
											</div>
										</td>
										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														data-ng-model="row.bcamount" step="0.01"
														ng-change="tcamountCalculation(row.bcamount,trIndex,row)"
														name="bcamount{{trIndex}}" form-name="creditNoteForm"
														validation="pattern=/^[0-9-]+(\.[0-9-]{1,3})?$/:alt=BC Amount Should be 2 digit|required"
														friendly-name="{{ 'Row' + ($index+1) + '(BC Amount)'}}" />
												</div>
											</div>
										</td>

									</tr>
									<!-- VAT line - same single line item VAT the General Invoice screen uses -->
									<tr
										ng-if="row.crdtlAccountHead && (creditnoteAcctData.companyCode=='C0001' || creditnoteAcctData.companyCode=='C0029' || creditnoteAcctData.companyCode=='C0033')">
										<td ng-if="creditnoteAcctData.companyCode=='C0001'">Currency
											(AED) Ex Rate:3.67</td>
										<td ng-if="creditnoteAcctData.companyCode=='C0029'">Currency
											(MYR) Ex Rate:4</td>
										<td ng-if="creditnoteAcctData.companyCode=='C0033'">Currency
											(MYR) Ex Rate:4</td>
										<td><selectivity list="vatAccountList"
												property="row.vatAccount" id="vatAccount{{trIndex}}"
												ng-model="row.vatAccount" form-name="creditNoteForm"
												name="{{ 'vatAccount' + $index }}"
												friendly-name="{{ 'Row' + ($index+1) + '(VAT Account)'}}"></selectivity></td>
										<td><selectivity list="vatTypeList" property="row.vatCode"
												id="vatType{{trIndex}}" ng-model="row.vatCode"
												form-name="creditNoteForm" name="{{ 'vatType' + $index }}"
												friendly-name="{{ 'Row' + ($index+1) + '(VAT Type)'}}"></selectivity></td>
										<td><selectivity list="vatPercList" property="row.vatPerc"
												id="vatPerc{{trIndex}}" ng-model="row.vatPerc"
												form-name="creditNoteForm" name="{{ 'vatPerc' + $index }}"
												friendly-name="{{ 'Row' + ($index+1) + '(VAT Perc)'}}"></selectivity></td>
										<td></td>
										<td><input class="form-control input-sm text-right"
											type="text" ng-model="row.vatAed" id="VATTCamount{{trIndex}}"
											name="vatTcAmount{{trIndex}}" step="0.01" disabled
											friendly-name="{{ 'Row' + ($index+1) + '(VAT TC Amount)'}}">
										</td>
										<td><input class="form-control input-sm text-right"
											type="text" ng-model="row.vatUsd" id="VATBCamount{{trIndex}}"
											name="vatBcAmount{{trIndex}}" step="0.01" disabled
											friendly-name="{{ 'Row' + ($index+1) + '(VAT BC Amount)'}}">
										</td>
									</tr>
									<tr>
										<td colspan="12">
												<div class="col-sm-12" ng-if="creditnoteAcctData.companyCode=='C0003'">
												<!-- Attributes list -->
												<!-- <div class="col-sm-3" >
	        	<label class="col-md-5 control-label"> Attriutes </label>
	        	</div> -->
	        	
	        	
	        	                    	<div class="col-sm-2 padding-top-5">
												
													<label class="col-md-4 control-label"> Voyage </label>
													<div class="col-md-8">
														<input type="text" class="form-control input-sm"
															id="voyageCode{{trIndex}}" ng-model="row.voyageCode"
															name="voyageCode" ng-disabled="true" />
														
													</div>
												</div>
												
												
												
													<div class="col-sm-2 padding-top-5">
													
													<label class="col-md-5 control-label"> Vessel </label>
													<div class="col-md-7">
													
													<input type="text" class="form-control input-sm"
															id="vesselCode{{trIndex}}" ng-model="row.vesselCode"
															name="vesselCode" ng-disabled="true" />
													
													</div>
												</div>
												</div>
										
										
											<div class="col-sm-12" ng-if="creditnoteAcctData.companyCode!='C0003'">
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
															name="txtSubAccountCode{{trIndex}}"
															friendly-name="{{ 'Row' + ($index+1) + '(Voyage)'}}"
															form-name="creditNoteForm"> </selectivity>
													</div>


												</div>
												
												
											
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isVessel && !row.isVesselMan">
													<label class="col-md-5 control-label"> Vessel </label>
													<div class="col-md-7">
														<selectivity list="vesselList" property="row.vesselCode"
															id="vesselCode{{trIndex}}"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isVessel && row.isVesselMan">
													<label class="col-md-5 control-label"> Vessel </label>
													<div class="col-md-7">
														<selectivity list="vesselList" property="row.vesselCode"
															id="vesselCode{{trIndex}}" ng-model="row.vesselCode"
															name="vesselCode{{trIndex}}"
															friendly-name="{{ 'Row' + ($index+1) + '(Vessel)'}}"
															form-name="creditNoteForm"> </selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isService && !row.isServiceMan">
													<label class="col-md-5 control-label"> Service </label>
													<div class="col-md-7">
														<selectivity list="sectorList" property="row.sectorCode"
															id="sectorCode{{trIndex}}"></selectivity>
													</div>
												</div>
												<div class="col-sm-2 padding-top-5"
													ng-if="row.isService && row.isServiceMan">
													<label class="col-md-5 control-label"> Service </label>
													<div class="col-md-7">
														<selectivity list="sectorList" property="row.sectorCode"
															id="sectorCode{{trIndex}}" ng-model="row.sectorCode"
															name="sectorCode{{trIndex}}"
															friendly-name="{{ 'Row' + ($index+1) + '(Service)'}}"
															form-name="creditNoteForm"> </selectivity>
													</div>
												</div>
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
															form-name="creditNoteForm"> </selectivity>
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
															 name="portCode{{trIndex}}" validation="required"
															friendly-name="{{ 'Row' + $index + '(Port)'}}"
															> </selectivity>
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
															form-name="creditNoteForm"> </selectivity>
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
															form-name="creditNoteForm"> </selectivity>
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
															form-name="creditNoteForm"> </selectivity>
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
															form-name="creditNoteForm"> </selectivity>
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
															form-name="creditNoteForm"> </selectivity>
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
															form-name="creditNoteForm"> </selectivity>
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
											</div>
										</td>
									</tr>
								</tbody>
							</table>
							<div class="padding-right-5" id="AddOrRmvebtn">
								<button ng-click="addCredRow(creditnoteAcctData.credittables)"
									class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
									type="button">
									<i class="fa fa-plus"></i>
								</button>
								<button
									ng-click="removeCredRow(creditnoteAcctData.credittables)"
									class="btn btn-sm btn-danger" type="button" tooltip="Delete">
									<i class="fa  fa-trash-o"></i>
								</button>
							</div>
							<!-- /padding-right-5 - /AddOrRmvebtn -->
						</div>
						<!-- /table-responsive -->
						<div class="row">
							<div class="col-sm-12">
								<div class="form-group pull-right">

									<label class="col-md-2 control-label">Total Local Amt</label>
									<div class="col-md-2">
										<input type="text" class="form-control input-sm text-right"
											name="totalLocalAmount"
											data-ng-model="creditnoteAcctData.totalLocalAmount"
											ng-pattern="/^[0-9]+(\.[0-9]{1,3})?$/" step="0.01" disabled />
									</div>
									
									<label class="col-md-2 control-label">Total TC Amt</label>
									<div class="col-md-2">
										<input type="text" class="form-control input-sm text-right"
											name="totalTCAmount"
											data-ng-model="creditnoteAcctData.totalTCAmount"
											ng-pattern="/^[0-9]+(\.[0-9]{1,3})?$/" step="0.01" disabled />
									</div>

									<label class="col-md-2 control-label">Total BC Amt</label>
									<div class="col-md-2">
										<input type="text" class="form-control input-sm text-right"
											name="totalBCAmount"
											data-ng-model="creditnoteAcctData.totalBCAmount"
											ng-pattern="/^[0-9]+(\.[0-9]{1,3})?$/" step="0.01" disabled />
									</div>
								</div>
							</div>
						</div>
						<div class="row">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<div class="content">
									<div class="form-actions">
										<div class="row">
											<div class="col-md-12">
												<button class="btn btn-success" type="button" ng-if="!edit" ng-disabled="addblock"
													ng-click="submit(creditNoteForm)">
													<i class="fa fa-save"></i> Save
												</button>
												<button class="btn btn-success" type="button" ng-if="edit" ng-disabled="addblock"
													ng-click="submit(creditNoteForm)">
													<i class="fa fa-save"></i> Update
												</button>
												<button class="btn btn-danger" ng-click="cancel()"
													type="button">
													<i class="fa fa-close"></i> Cancel
												</button>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</form>
				</div>
			</div>
		</div>