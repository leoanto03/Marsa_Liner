
<style>
.switch {
  position: relative;
  display: inline-block;
  width: 44px;
  height: 22px;
}
.switch input {
  opacity: 0;
  width: 0;
  height: 0;
}
.slider {
  position: absolute;
  cursor: pointer;
  inset: 0;
  background-color: #ccc;
  transition: .3s;
  border-radius: 22px;
}
.slider:before {
  position: absolute;
  content: "";
  height: 18px;
  width: 18px;
  left: 2px;
  bottom: 2px;
  background-color: white;
  transition: .3s;
  border-radius: 50%;
}
input:checked + .slider {
  background-color: #337ab7;
}
input:checked + .slider:before {
  transform: translateX(22px);
}
</style>


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.finance.transaction.creditnotehdr.list">Transactions</a>
				</li>
				<li><a x-ui-sref="app.finance.transaction.creditnotehdr.list">Cash
						Bank Payment</a></li>
				<li><a x-ui-sref="#">Add</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="cashbankpaymentForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12">
						<div class="col-sm-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Payment Date<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<!-- <div class="input-group input-append date" id="cashbankPmt_Date">
			          <input type="text" class="form-control input-sm" name="PaymentDate" id="txtCashbankPmtDate"
			          ng-model="cashbankpaymentModelData.cashbankPmtDate" placeholder='dd/mm/yyyy'  ng-change="checkDatesCL(cashbankpaymentModelData.cashbankPmtDate)" 
			          validation="required" friendly-name="Payment Date" />
			          <span class="input-group-addon add-on">
			           <span class="glyphicon glyphicon-calendar"></span>
			          </span>
			        </div> -->

									<ng-bs3-datepicker
										data-ng-model="cashbankpaymentModelData.cashbankPmtDate"
										id="cashbankPmtDate" name="cashbankPmtDate"
										form-name="cashbankpaymentForm"
										data-ng-change="checkDatesCL(cashbankpaymentModelData.cashbankPmtDate)"
										friendly-name="Payment Date" validation="required" />
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">Company<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity ng-if="edit" disabled="edit" list="companyList"
										property="cashbankpaymentModelData.companyName"
										id="cmbCompanyName" form-name="cashbankpaymentForm"
										validation="required" friendly-name="Company"
										name="cmbCompanyName"
										ng-model="cashbankpaymentModelData.companyName"></selectivity>
								</div>
								<div class="col-md-7">
									<selectivity ng-if="!edit" list="companyList"
										property="cashbankpaymentModelData.companyName"
										id="cmbCompanyName" form-name="cashbankpaymentForm"
										validation="required" friendly-name="Company"
										name="cmbCompanyName"
										ng-model="cashbankpaymentModelData.companyName"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Payment Type<span
									style="color: red;"> *</span></label>
								<div class="col-md-7 ">
									<selectivity list="pmtTypeList"
										property="cashbankpaymentModelData.pmtType" id="pmtType"
										validation="required" friendly-name="Payment Type"
										form-name="cashbankpaymentForm" name="pmtType"
										ng-model="cashbankpaymentModelData.pmtType"></selectivity>
								</div>
							</div>
							<div class="form-group" id="bankaccountgroup"
								ng-if="pmtTypeGroup.show">
								<label class="col-md-5 control-label">Bank Acct<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity list="bankAccountList"
										property="cashbankpaymentModelData.accountName"
										form-name="cashbankpaymentForm" id="accountbankName"
										object="acctList" validation="required"
										friendly-name="Bank Account" name="accountbankName"
										ng-model="cashbankpaymentModelData.accountName"></selectivity>
								</div>
							</div>
							<div class="form-group" id="cashaccountgroup"
								ng-if="!(pmtTypeGroup.show)">
								<label class="col-md-5 control-label">Cash Acct<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity list="cashAccountList"
										property="cashbankpaymentModelData.accountName"
										form-name="cashbankpaymentForm" id="account	Name"
										object="acctList" validation="required"
										friendly-name="Cash Account" name="accountcashName"
										ng-model="cashbankpaymentModelData.accountName"></selectivity>
								</div>
							</div>
									<div class="form-group">
								<label class="col-md-5 control-label">File Upload</label>
								<div class="col-md-7">
									<div class="input-group">
										<input type="file" class="form-control input-sm"
											name="excelfile" ng-model="excelfile"
											form-name="cashbankpaymentForm"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-disabled="cashbankpaymentModelData.addblock" ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File" form-name="cashbankpaymentForm">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>
								</div>


							</div>
							
							
							<div class="col-sm-12 col-md-12 col-lg-12c" ng-if = "cashbankpaymentModelData.cbVoucherNo != ''">
										<div class=""
											ng-repeat="(tIndex, filelist) in cashbankpaymentModelData.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} )
												<a href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
													download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>

											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>

										</div>
									</div>
							
							
							
							
							
							
						</div>
						<div class="col-sm-4">

							<div class="form-group">
								<label class="col-md-5 control-label">Currency<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<selectivity list="currencyList"
										property="cashbankpaymentModelData.currencyCode"
										id="currencyCode" name="currencyCode"
										ng-model="cashbankpaymentModelData.currencyCode"
										validation="required" friendly-name="Currency"
										disabled=isCurrency form-name="cashbankpaymentForm"></selectivity>
									<!-- <input type="text" class="form-control input-sm" id="currencyCode" name="currencyCode"
		        	ng-model="cashbankpaymentModelData.currencyCode" validation="required" friendly-name="Currency" readonly /> -->
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Exchange Rate<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="exgRate" name="exgRate"
										ng-blur="exchageratehdr(cashbankpaymentModelData.exchangeRate)"
										ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
										ng-model="cashbankpaymentModelData.exchangeRate"
										validation="required" friendly-name="Exchange Rate" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Paid To</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="paidTo"
										name="paidTo" ng-model="cashbankpaymentModelData.paidTo"
										validation="required" friendly-name="Paid to" />
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">TC Amount<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="tcAmount" name="tcAmount"
										ng-model="cashbankpaymentModelData.tcAmountHdr" disabled="true"
										ng-keyup="tcToBcHdrAmtCalculation(cashbankpaymentModelData.tcAmountHdr)"
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
										step="0.01" friendly-name="TC Amount" />
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Local Amount(AED)<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="tcAmount" name="localAmount" disabled="true"
										ng-model="cashbankpaymentModelData.localAmount"
										step="0.01" />
								</div>
							</div>


						</div>
						<div class="col-sm-4">
							<div class="form-group" ng-if="pmtTypeGroup.show && cashbankpaymentModelData.bankMode==='CHEQUE'">
								<label class="col-md-5 control-label">Cheque No
								 <span
									style="color: red;"> *</span> 
									</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="chequeNo"
										name="chequeNo" ng-model="cashbankpaymentModelData.chequeNo" 
										 friendly-name="Cheque No"
										form-name="cashbankpaymentForm" />
								</div>
							</div>
							<div class="form-group" ng-show="pmtTypeGroup.show && cashbankpaymentModelData.bankMode==='CHEQUE'">
								<label class="col-md-5 control-label">Cheque Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="cheque_Date">
										<input type="text" class="form-control input-sm"
											name="ReceiptDate" id="txtChequeDate" 
											ng-model="cashbankpaymentModelData.chequeDate"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
						 	<div class="form-group" ng-if="pmtTypeGroup.show && cashbankpaymentModelData.bankMode==='TT'">
								<label class="col-md-5 control-label">TT
					 
									</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm" id="chequeNo"
										name="chequeNo" ng-model="cashbankpaymentModelData.chequeNo" 
										 friendly-name="Cheque No"
										form-name="cashbankpaymentForm" />
								</div>
							</div>
							<div class="form-group" ng-show="pmtTypeGroup.show && cashbankpaymentModelData.bankMode==='TT'">
								<label class="col-md-5 control-label">TT Date</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="cheque_Date">
										<input type="text" class="form-control input-sm"
											name="ReceiptDate" id="txtChequeDate"
											ng-model="cashbankpaymentModelData.chequeDate" 
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div> 

							<div class="form-group">
								<label class="col-md-5 control-label">Narration<span
									style="color: red;"> *</span></label>
								<div class="col-md-7">
									<input type="text" cols="5" rows="2"
										class="form-control input-sm" id="narration" name="narration"
										ng-model="cashbankpaymentModelData.narration" readonly="true"
										validation="required" friendly-name="Narration" ng-blur="checkNarpor(cashbankpaymentModelData.narration)"></input>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">BC
									Amount({{companyCurrency}})<span style="color: red;"> *</span>
								</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm text-right"
										id="bcAmount" name="bcAmount"
										ng-model="cashbankpaymentModelData.bcAmountHdr" disabled="true"
										ng-blur="bcToTcHdrAmtCalculation(cashbankpaymentModelData.bcAmountHdr)"
										validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
										step="0.01" friendly-name="BC Amount" />
								</div>
							</div>
							
							<div class="col-sm-12 col-md-12 col-lg-12c" ng-if = "cashbankpaymentModelData.cbVoucherNo == null || cashbankpaymentModelData.cbVoucherNo == '' || cashbankpaymentModelData.cbVoucherNo == undefined">
								<div class=""
									ng-repeat="(tIndex, filelist) in cashbankpaymentModelData.files">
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
							<div class="form-group" ng-show="pmtTypeGroup.show">
								<label class="col-md-5 control-label">Payment Mode</label>

								<div class="col-md-7">
									<div class="toggle-wrapper">
										<span class="toggle-text">Cheque</span> <label class="switch">
											<input type="checkbox"
											ng-model="cashbankpaymentModelData.bankMode"
											ng-true-value="'TT'" ng-false-value="'CHEQUE'"> <span
											class="slider round"></span>
										</label> <span class="toggle-text">TT</span>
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
								<!-- <th colspan=1 class="width_10 text-center">Sub Group</th> -->
								<th colspan=1 class="width_13 text-center">Company<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_15 text-center">Account Name<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_13 text-center">Sub Account Code<span
								      style="color:red;"> *</span></th>
								<th colspan=1 class="width_13 text-center">Short Detail<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_8 text-center">Currency<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_8 text-center">Ex. Rate<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_10 text-center">Local Amt(AED)<span
									style="color: red;"> *</span></th>
								<th colspan=1 class="width_10 text-center">TC Amt<span
									style="color: red;"> *</span></th>
								<th colspan=1 class=" width_10 text-center">BC
									Amt({{companyCurrency}})<span style="color: red;"> *</span>
								</th>
								<th colspan=1 class="width_1"></th>
							</tr>
						</thead>
						<!-- <tbody ng-repeat="(trIndex, row) in cbptable.cbpTblRow"> -->
						<tbody
							ng-repeat="(trIndex, row) in cashbankpaymentModelData.cbptables"
							ng-controller="tableCtrlCP">

							<tr>
								<td><label class="i-checks m-b-none">  <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
								<td class="padding-both-side-2"><selectivity
										list="companyList" property="row.companyCode"
										id="companyCode{{trIndex}}" ng-model="row.companyCode"
										validation="required" name="companyCode{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(Company)'}}"
										form-name="cashbankpaymentForm"></selectivity></td>

								<td class="padding-both-side-2"><selectivity
										list="cbpdtlAcctHeadList" property="row.cbpdtlAccountHead"
										id="account{{trIndex}}" ng-model="row.cbpdtlAccountHead"
										validation="required" name="AccountName{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(Account Name)'}}"
										form-name="cashbankpaymentForm"></selectivity></td>
								<!-- Sub Account Code -->
								<td class="padding-both-side-2">
									<div class="col-xs-12" ng-if="!row.isSubAccountCode">
										<selectivity list="row.subAccountCodeList"
											property="row.cbdtlsubAccountCode"
											id="txtSubAccountCode{{trIndex}}"
											ng-model="row.cbdtlsubAccountCode"
											name="txtSubAccountCode{{trIndex}}"
											disabled="!row.isSubAccountCode"> </selectivity>
									</div>
									<div class="col-xs-12"
										ng-if="row.isSubAccountCode && row.isSubAccountCodeMAN">
										<selectivity list="row.subAccountCodeList"
											property="row.cbdtlsubAccountCode"
											id="txtSubAccountCode{{trIndex}}"
											ng-model="row.cbdtlsubAccountCode" validation="required"
											name="txtSubAccountCode{{trIndex}}"
											friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}"
											form-name="cashbankpaymentForm"> </selectivity>
									</div>

									<div class="col-xs-12"
										ng-if="row.isSubAccountCode && !row.isSubAccountCodeMAN">
										<selectivity list="row.subAccountCodeList"
											property="row.cbdtlsubAccountCode"
											id="txtSubAccountCode{{trIndex}}" 
											ng-model="row.cbdtlsubAccountCode" validation="required"
											form-name="cashbankpaymentForm"> </selectivity>
									</div> <!--   <div class="col-xs-12" ng-if="row.isSubAccountCode">
					<selectivity list="row.subAccountCodeList"
						property="row.cbdtlsubAccountCode"
						id="txtSubAccountCode{{trIndex}}"
						ng-model="row.cbdtlsubAccountCode" validation="required"
						name="txtSubAccountCode{{trIndex}}"
						friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}"
						form-name="cashbankpaymentForm"
						>
					</selectivity>
					</div> -->
								</td>
								<!-- code changed for Auto suggestion text box -->
								<td class="padding-both-side-2">
									<div class="row">
										<div class="col-xs-12">
											<div class="col-xs-9 pull-left">
												<input type="text" class="form-control input-sm"
													name="pmtOrderNo" ng-model="row.cbpdtlPmtOrderNo"
													validation="required" name="shortDetail{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Short Detail)'}}"
													form-name="cashbankpaymentForm" id="pmtOrderNo"
													typeahead="ac.id as ac.id for ac in row.pmtOrderNoList| filter:$viewValue |limitTo:10"
													typeahead-min-length='1' />
											</div>
											<div class="col-xs-3 pull-left">
											
												<label class="line-height-30 cursor-pointer"
													ng-if="row.isTradeCreditors &&  !isView"
													data-ng-click="showPaymentInvoicePopup(trIndex,row)">
													<i class="fa fa-expand"></i>
												</label>
											</div>
										</div>
									</div>
								</td>
								<td class="width_10">
									<!-- <input type="text" class="form-control input-sm" id="cbpdtlCurrencyCode{{trIndex}}"
	            			ng-model="row.cbpdtlCurrencyCode" validation="required"  name="currency{{trIndex}}"
							friendly-name="{{ 'Row' + $index + '(Currency)'}}" readonly></selectivity> -->
                                     <div class="row">
										<div class="row"
											ng-if="((row.companyCode=='C0001' && row.cbdtlsubAccountCode!='VSUN0001') || (row.companyCode=='C0028' && row.cbdtlsubAccountCode!='VGFS0002' && row.cbdtlsubAccountCode!='VGLO0005' && row.cbdtlsubAccountCode!='VSIM0012' && row.cbdtlsubAccountCode!='VSUN0001' && row.cbdtlsubAccountCode!='VBEN0001' && row.cbdtlsubAccountCode!='VFOC0001')) && (row.companyCode=='C0028' && row.cbpdtlAccountHead!='10040007' && row.cbdtlsubAccountCode!='VSUN0001') && (!row.isCurrencyBlocked && row.isSubAccountCode==true && row.cbdtlsubAccountCode.startsWith('V')  )">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required" disabled="row.cbpdtlAccountHead=='20010001'"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm" ></selectivity>
										</div>
										
										<div class="row"
											ng-if="((row.companyCode=='C0001' && row.cbdtlsubAccountCode!='VSUN0001') || (row.companyCode=='C0028' && row.cbdtlsubAccountCode!='VGFS0002' && row.cbdtlsubAccountCode!='VGLO0005' && row.cbdtlsubAccountCode!='VSIM0012' && row.cbdtlsubAccountCode!='VSUN0001' && row.cbdtlsubAccountCode!='VBEN0001' && row.cbdtlsubAccountCode!='VFOC0001')) && (row.companyCode=='C0028' && row.cbpdtlAccountHead!='10040007' && row.cbdtlsubAccountCode=='VSUN0001') && (!row.isCurrencyBlocked && row.isSubAccountCode==true && row.cbdtlsubAccountCode.startsWith('V')  )">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required" disabled="row.cbpdtlAccountHead=='20010001'"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm" ></selectivity>
										</div>
										
											<div class="row"
											ng-if="((row.companyCode=='C0001' && row.cbdtlsubAccountCode!='VSUN0001') || (row.companyCode=='C0028' && row.cbdtlsubAccountCode!='VGFS0002' && row.cbdtlsubAccountCode!='VGLO0005' && row.cbdtlsubAccountCode!='VSIM0012' && row.cbdtlsubAccountCode!='VSUN0001' && row.cbdtlsubAccountCode!='VBEN0001' && row.cbdtlsubAccountCode!='VFOC0001')) && (row.companyCode=='C0028' && row.cbpdtlAccountHead=='10040007' && row.cbdtlsubAccountCode!='VSUN0001') && (!row.isCurrencyBlocked && row.isSubAccountCode==true && row.cbdtlsubAccountCode.startsWith('V')  )">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required" disabled="row.cbpdtlAccountHead=='20010001'"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm" ></selectivity>
										</div>
										
										<div class="row"
											ng-if="((row.companyCode=='C0001' && row.cbdtlsubAccountCode!='VSUN0001')) && (!row.isCurrencyBlocked && row.isSubAccountCode==true && row.cbdtlsubAccountCode.startsWith('V')  )">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required" disabled="row.cbpdtlAccountHead=='20010001'"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm" ></selectivity>
										</div>
										
										
										
										<div class="row"
											ng-if="(row.companyCode=='C0029' || row.companyCode=='C0031' || row.companyCode=='C0032')|| (row.isCurrencyBlockRVed ) || (((row.companyCode!='C0001' || row.companyCode!='C0028') || row.isCurrencyBlocked ) && (row.isSubAccountCode==false||row.isSubAccountCode==true) && (!row.cbdtlsubAccountCode.startsWith('V') || row.isCurrencyBlocked))">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required" disabled="row.cbpdtlAccountHead=='20010001'"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm"></selectivity>
										</div>
										
											
										
										<div class="row"
											ng-if="(row.companyCode=='C0028' && row.cbdtlsubAccountCode=='VGFS0002') || (row.companyCode=='C0028' && row.cbdtlsubAccountCode=='VSIM0012') || (row.companyCode=='C0028' && row.cbdtlsubAccountCode=='VGLO0005')  || (row.companyCode=='C0028' && row.cbdtlsubAccountCode=='VSUN0001')  || (row.companyCode=='C0028' && row.cbdtlsubAccountCode=='VFOC0001') || (row.companyCode=='C0028' && row.cbdtlsubAccountCode=='VBEN0001') || (row.companyCode=='C0028' && row.cbpdtlAccountHead=='10040007' && row.cbdtlsubAccountCode=='VSUN0001') || (row.companyCode=='C0001' && row.cbdtlsubAccountCode=='VSUN0001')">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required" disabled="row.cbpdtlAccountHead=='20010001'"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm"></selectivity>
										</div>
										
										
										
										
										
									</div> <!-- <div class="row">
										<div class="col-xs-12" ng-if="row.isCurrencyBlocked">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												property="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm"
												disabled="row.isCurrencyBlocked"></selectivity>
										</div>
										 <div class="col-xs-12" ng-if="row.isCurrencyBlocked && row.companyCode='C0029' || row.isCurrencyBlocked && row.companyCode='C0030'">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm" ></selectivity>
										</div> 
										
										<div class="col-xs-12" ng-if="!row.isCurrencyBlocked&&row.isSubAccountCode==true&&row.companyCode=='C0001' ||!row.isCurrencyBlocked&&row.isSubAccountCode==true&&row.companyCode=='C0028'">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm" disabled="true"></selectivity>
										</div>
										
										<div class="col-xs-12" ng-if="!row.isCurrencyBlocked&&row.isSubAccountCode!=true&&row.companyCode!='C0001' ||!row.isCurrencyBlocked&&row.isSubAccountCode!=true&&row.companyCode!='C0028'">
											<selectivity list="currencyList"
												property="row.cbpdtlCurrencyCode" id="currency{{trIndex}}"
												object="currency" name="currency{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.cbpdtlCurrencyCode"
												form-name="cashbankpaymentForm" ></selectivity>
										</div>

									</div> -->

								</td>
								
								<td><input type="text"
									class="form-control input-sm text-right"
									id="cbpdtlExgRate{{trIndex}}"
									ng-keyup="amountCalculationexchange(row.cbpdtlExgRate,trIndex,row)"
									data-ng-model="row.cbpdtlExgRate" validation="required"
									name="cbpdtlExgRate{{trIndex}}"  ng-readonly="row.cbpdtlAccountHead=='20010001'"
									friendly-name="{{ 'Row' + $index + '(Exchange Rate)'}}"
									ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" /></td>

								<td><input type="text"
									class="form-control input-sm text-right" name="localAmount"
									data-ng-model="row.localAmount"
									step="0.01" name="cbpDtllocalAmount{trIndex}}" disabled="true" step="0.01"  ng-pattern="/^\d+(\.\d{1,3})?$/"  /></td>
									
								<td><input type="text"
									class="form-control input-sm text-right" name="cbpDtlTcAmount"
									data-ng-model="row.cbpDtlTcAmount"
									ng-keyup="tcToBcAmountCalculation(row.cbpDtlTcAmount,trIndex,row)"
									validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required" disabled="true"
									step="0.01" name="cbpDtlTcAmount{{trIndex}}" ng-readonly="row.cbpdtlAccountHead=='20010001'"
									friendly-name="{{ 'Row' + $index + '(TC Amount)'}}" /></td>

								<td><input type="text"
									class="form-control input-sm text-right" name="cbpDtlBcAmount"
									data-ng-model="row.cbpDtlBcAmount"
									ng-blur="bcToTcAmountCalculation(row.cbpDtlBcAmount,trIndex,row)"
									validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required" disabled="true"
									step="0.01" name="cbpDtlBcAmount{{trIndex}}" ng-readonly="row.cbpdtlAccountHead=='20010001'"
									friendly-name="{{ 'Row' + $index + '(BC Amount)'}}" /></td>

							</tr>
							<tr>
								<td colspan="12">
									<div class="col-sm-12">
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
													validation="required" name="voyageCode{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Voyage)'}}"
													form-name="cashbankpaymentForm">
												</selectivity>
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
													validation="required" name="vesselCode{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Vessel)'}}"
													form-name="cashbankpaymentForm">
												</selectivity>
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
													validation="required" name="sectorCode{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Service)'}}"
													form-name="cashbankpaymentForm">
												</selectivity>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5"
											ng-if="row.isEmployee && !row.isEmployeeMan">
											<label class="col-md-5 control-label"> Employee </label>
											<div class="col-md-7">
												<selectivity list="employeeList" property="row.employeeCode"
													id="employeeCode{{trIndex}}"></selectivity>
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
													form-name="cashbankpaymentForm">
												</selectivity>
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
													form-name="cashbankpaymentForm">
												</selectivity>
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
										<!-- 						< shakthi added - Jv Type as attribute > -->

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

										<!--                            END             < shakthi added - Jv Type as attribute > -->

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
													form-name="cashbankpaymentForm">
												</selectivity>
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
													form-name="cashbankpaymentForm">
												</selectivity>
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
													form-name="cashbankpaymentForm">
												</selectivity>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5"
											ng-if="row.isCustomer && !row.isCustomerMan">
											<label class="col-md-5 control-label"> Customer </label>
											<div class="col-md-7">
												<selectivity list="customerList" property="row.customerCode"
													id="customerCode{{trIndex}}"></selectivity>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5"
											ng-if="row.isCustomer && row.isCustomerMan">
											<label class="col-md-5 control-label"> Customer </label>
											<div class="col-md-7">
												<selectivity list="customerList" property="row.customerCode"
													id="customerCode{{trIndex}}" ng-model="row.customerCode"
													validation="required" name="customerCode{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Customer)'}}"
													form-name="cashbankpaymentForm">
												</selectivity>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5"
											ng-if="row.isSupplier && !row.isSupplierMan">
											<label class="col-md-5 control-label"> Supplier </label>
											<div class="col-md-7">
												<selectivity list="supplierList" property="row.supplierCode"
													id="supplierCode{{trIndex}}"></selectivity>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5"
											ng-if="row.isSupplier && row.isSupplierMan">
											<label class="col-md-5 control-label"> Supplier </label>
											<div class="col-md-7">
												<selectivity list="supplierList" property="row.supplierCode"
													id="supplierCode{{trIndex}}" ng-model="row.supplierCode"
													validation="required" name="supplierCode{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Supplier)'}}"
													form-name="cashbankpaymentForm">
												</selectivity>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5"
											ng-if="row.isDesignation && !row.isDesignationMan">
											<label class="col-md-5 control-label"> Designation </label>
											<div class="col-md-7">
												<selectivity list="designationList"
													property="row.designationCode"
													id="designationCode{{trIndex}}"></selectivity>
											</div>
										</div>

										<div class="col-sm-2 padding-top-5"
											ng-if="row.isDesignation && row.isDesignationMan">
											<label class="col-md-5 control-label"> Designation </label>
											<div class="col-md-7">
												<selectivity list="designationList"
													property="row.designationCode"
													id="designationCode{{trIndex}}"
													ng-model="row.designationCode" validation="required"
													name="designationCode{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Designation)'}}"
													form-name="cashbankpaymentForm">
												</selectivity>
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
														name="txtfromDate{{trIndex}}" id="txtfromDate{{trIndex}}"
														ng-model="row.fromDate" placeholder='dd/mm/yyyy' /> <span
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
					<!-- <div class="padding-right-5" id="AddOrRmvebtn">
						<button ng-click="addCBPmtRow(cashbankpaymentModelData.cbptables)"
							class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
							type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button
							ng-click="removeCBPmtRow(cashbankpaymentModelData.cbptables)"
							class="btn btn-sm btn-danger" type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div> -->
					<!-- /padding-right-5 - /AddOrRmvebtn -->
					<div class="row">
						<div class="col-sm-12">
							<div class="form-group pull-right">

                               <label class="col-md-2 control-label">Total Local Amt(AED)</label>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm text-right"
										name="totalTCAmount"
										data-ng-model="cbpmtDtlTotalAmt.totallocalAmount"
										ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled />
								</div>
								
								<label class="col-md-2 control-label">Total TC Amt</label>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm text-right"
										name="totalTCAmount"
										data-ng-model="cbpmtDtlTotalAmt.totalTCAmount"
										ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled />
								</div>

								<label class="col-md-2 control-label">Total BC Amt</label>
								<div class="col-md-2">
									<input type="text" class="form-control input-sm text-right"
										name="totalBCAmount"
										data-ng-model="cbpmtDtlTotalAmt.totalBCAmount"
										ng-pattern="/^[0-9]+(\.[0-9]{1,2})?$/" step="0.01" disabled />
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
											<button class="btn btn-success" type="button" ng-if="!edit"
												ng-click="submit(cashbankpaymentForm,cashbankpaymentModelData.cbptables)">
												<i class="fa fa-save"></i> Save
											</button>
											<!-- <button class="btn btn-success" type="button" ng-if="edit" ng-click="submit(cashbankpaymentForm)" >
	           <i class="fa fa-save"></i>
	           Update
	          </button> -->
											<button class="btn btn-danger" ng-click="cancel()"
												type="button">
												<i class="fa fa-close"></i> Cancel
											</button>
											<!--    ng-if="draft==false" -->
											<button class="btn btn-success"
												ng-click="submitDraft(cashbankpaymentForm,cashbankpaymentModelData.cbptables)">
												<i class="fa fa-save"></i> Save as Draft
											</button>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>

				</div>
				<!-- /table-responsive -->

			</form>
		</div>
	</div>
</div>