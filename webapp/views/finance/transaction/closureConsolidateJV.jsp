<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>Finance</a></li>
				<li><a>Transaction</a></li>
				<li><a x-ui-sref="app.finance.transaction.journalvoucher.list">Journal
						Voucher</a></li>
				<li><a x-ui-sref="'app.finance.transaction.journalvoucher.add">Consolidate
						Closure JV</a></li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="journalVoucherForm">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-msd-4 col-lg-4">
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-6">JV
									Date<span style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<ng-bs3-datepicker data-ng-model="popUpJV.dataOfIssue"
										id="dataOfIssue" name="dataOfIssue"
										data-ng-change="checkDatesCL(popUpJV.dataOfIssue)"
										friendly-name="From Date" validation="required" />
									<ng-bs3-datepicker data-ng-model="popUpJV.dataOfIssue"
										id="dataOfIssue" name="dataOfIssue"
										form-name="journalVoucherForm"
										data-ng-change="checkDatesCL(popUpJV.dataOfIssue)"
										friendly-name="JV Date" validation="required" />
									<!--  </div> -->
								</div>
							</div>
						</div>
						<div class="col-sm-4 col-msd-4 col-lg-4">
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Narration<span
									style="color: red;">*</span></label>
								<div class="col-md-6">
									<textarea id="txtNarration" ng-model="popUpJV.narration"
										name="Narration" friendly-name="Narration"
										validation="required" class="custom-scroll width_100" rows="1"></textarea>
								</div>
							</div>
						</div>
						<!-- <div class="col-sm-4 col-msd-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-5 control-label">File Upload <span
									style="color: red;"> * </span></label>
								<div class="col-md-7">
									<div class="input-group">
										<input type="file" class="form-control input-sm"
											name="excelfile" ng-model="excelfile"
											form-name="journalVoucherForm"
											onchange="angular.element(this).scope().uploadFile(this)" />

										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-disabled="popUpJV.addblock"
												ng-click="adduploadfiles()" data-toggle="tooltip"
												title="Add File" form-name="journalVoucherForm">
												<i class="fa fa-plus"></i>
											</button>
										</span>
									</div>
								</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-12 col-lg-12c">
							<div class=""
								ng-repeat="(tIndex, filelist) in popUpJV.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
									href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
									download="{{filelist.filename}}"></a>
								<div ng-if="filelist.invoiceno!=''">
									{{tIndex+1}} ) <a
										href="quotationfilePath/{{filelist.invoiceno}}/{{filelist.filename}}"
										download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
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
						</div> -->

						<div class="col-sm-4 col-msd-4 col-lg-4">
							<div class="form-group">
								<label class="col-md-7 control-label">Exg. Rate
									Loss/Gain <span style="color: red;"></span>
								</label>

								<div class="col-md-5">
									<selectivity list="activeList"
										property="popUpJV.autoFlag"
										ng-model="popUpJV.autoFlag" id="autoFlag"
										name="autoFlag" friendly-name="autoFlag"
										form-name="journalVoucherForm" disabled="true"></selectivity>
								</div>

							</div>


						</div>

						<div class="col-sm-4 col-msd-4 col-lg-4">
							<div class="form-group">
								<label class="control-label col-md-5">Is Trade
									Transaction</label>
								<div class="col-md-5">
									<input type="checkbox" class="checkbox style-0"
										checked="checked" name="ttl"
										ng-model="popUpJV.tradeflag"  disabled="true">
								</div>
							</div>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
						</div>
					</div>
					<!-- /col-sm-12 -->
				</div>
				<!-- /row -->

				<div class="table-responsive clear">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>
								<th class="width_1 text-center padding-both-side-2"></th>
								<!-- <th class="text-center padding-both-side-2">Sub Group</th> -->
								<th class="width_10 text-center padding-both-side-2">Company<span
									style="color: red;">*</span></th>
								<th class="width_10 text-center padding-both-side-2">Account
									Head<span style="color: red;">*</span>
								</th>
								<th class="width_10 text-center padding-both-side-2">Sub
									Account Code</th>
								<th class="width_10 text-center padding-both-side-2">Narration<span
									style="color: red;">*</span></th>
								<th class="width_6 text-center padding-both-side-2">Cur<span
									style="color: red;">*</span></th>
								<th class="width_6 text-center padding-both-side-2">Rate<span
									style="color: red;">*</span></th>
								<th class="width_6 text-center padding-both-side-2">TC
									Debit<span style="color: red;">*</span>
								</th>
								<th class="width_6 text-center padding-both-side-2">BC
									Debit({{companyCurrency}})<span style="color: red;">*</span>
								</th>
								<th class="width_6 text-center padding-both-side-2">TC
									Credit<span style="color: red;">*</span>
								</th>
								<th class="width_6 text-center padding-both-side-2">BC
									Credit({{companyCurrency}})<span style="color: red;">*</span>
								</th>
							</tr>
						</thead>
						<!-- <tbody ng-repeat="(trIndex, row) in table.row" ng-controller="tableCtrl"> -->
						<tbody ng-repeat="(trIndex, row) in popUpJV.tables" style="border: dashed;" >
							<tr>
								<td class="padding-both-side-2"><label
									class="i-checks m-b`-none"> <input type="checkbox"
										ng-model="row.select" id="select{{trIndex}}" /><i></i></label></td>
								<td class="padding-both-side-2"><selectivity
										list="companyList" property="row.companyCode"
										id="companyCode{{trIndex}}" ng-model="row.companyCode"
										name="companyCode{{trIndex}}"
										friendly-name="{{ 'Row' + $index + '(Company)'}}"
										form-name="journalVoucherForm" disabled="true"></selectivity>
								</td>
								<td class="padding-both-side-2"><selectivity
										list="accountHeadList" property="row.accountCode"
										ng-model="row.accountCode" id="txtAccountCode{{trIndex}}"
										name="AccountCode{{trIndex}}" validation="required"
										friendly-name="{{ 'Row' + $index + '(Account Head)'}}"
										form-name="journalVoucherForm" disabled="true"></selectivity></td>
								<td>
									<div class="col-xs-12">
										<selectivity list="row.subAccountCodeList"
											property="row.subAccountCode"
											id="txtSubAccountCode{{trIndex}}"
											ng-model="row.subAccountCode"
											name="txtSubAccountCode{{trIndex}}"
											friendly-name="{{ 'Row' + $index + '(Sub Account Code)'}}"
											form-name="journalVoucherForm"
											disabled="true"> </selectivity>
									</div>
								</td>
								<td class="padding-both-side-2"><input type="text"
									class="form-control input-sm journalVoucher-textBox"
									ng-model="row.narration" name="narration{{trIndex}}"
									validation="required"
									friendly-name="{{ 'Row' + $index + '(Narration)'}}" disabled="true"></td>
								<td class="padding-both-side-2">
									<div class="col-xs-12">
										<div class="row">
											<selectivity list="currencyList" property="row.currency"
												id="currency{{trIndex}}" object="currency"
												name="currency{{trIndex}}" validation="required"
												friendly-name="{{ 'Row' + $index + '(Currency)'}}"
												ng-model="row.currency" property="row.currency"
												form-name="journalVoucherForm" disabled="true"></selectivity>
										</div>
									</div>

								</td>
								<td class="padding-both-side-2">
									<input type="text"
									class="form-control input-sm journalVoucher-textBox text-right"
									ng-model="row.exchangeRate" name="exrate{{trIndex}}"
									friendly-name="{{ 'Row' + $index + '(Exchange rate)'}}"
									ng-pattern-restrict="^\d+(?:\.\d{0,3})?$" disabled="true">
								</td>

								<td class="padding-both-side-2"><input type="text"
									class="form-control input-sm journalVoucher-textBox text-right"
									ng-model="row.tcDebitAmount" ng-keyup="numberCheck(row)"
									ng-change="TCtoBCAmountCalculationForPartyAccountDetTbl(row.tcDebitAmount,trIndex,row)"
									name="tcDebitAmount{{trIndex}}" disabled="true"
									friendly-name="{{ 'Row' + $index + '(TC Debit Amount)'}}"
									format-number /></td>
								<td class="padding-both-side-2"><input type="text"
									class="form-control input-sm journalVoucher-textBox text-right"
									ng-model="row.bcDebitAmount" ng-keyup="numberCheck(row)"
									ng-blur="BCtoTCAmountCalculationForPartyAccountDetTbl(row.bcDebitAmount,trIndex,row)"
									name="bcDebitAmount{{trIndex}}" disabled="true"
									friendly-name="{{ 'Row' + $index + '(BC Debit Amount)'}}"
									format-number /></td>
								<td class="padding-both-side-2"><input type="text"
									class="form-control input-sm  journalVoucher-textBox text-right"
									ng-model="row.tcCreditAmount" ng-keyup="numberCheck(row)"
									ng-change="TCtoBCAmountCalculation(row.tcCreditAmount,trIndex,row)"
									name="tcCreditAmount{{trIndex}}" disabled="true"
									friendly-name="{{ 'Row' + $index + '(TC Credit Amount)'}}"
									format-number /></td>
								<td class="padding-both-side-2"><input type="text"
									class="form-control input-sm journalVoucher-textBox text-right"
									ng-model="row.bcCreditAmount" ng-keyup="numberCheck(row)"
									ng-blur="BCtoTCAmountCalculation(row.bcCreditAmount,trIndex,row)"
									name="bcCreditAmount{{trIndex}}" disabled="true"
									friendly-name="{{ 'Row' + $index + '(BC Credit Amount)'}}"
									format-number /></td>
							</tr>
							<!-- Attributes list -->
							<tr>
								<td colspan="12">
									<div class="col-sm-12">
										<div class="col-sm-2 padding-top-5" >
											<label class="col-md-4 control-label"> Voyage </label>
											<div class="col-md-8">
												<selectivity list="voyageList" property="row.voyageCode"
													id="voyageCode{{trIndex}}" disabled="true"></selectivity>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5">
											<label class="col-md-5 control-label"> Vessel </label>
											<div class="col-md-7">
												<selectivity list="vesselList" property="row.vesselCode"
													id="vesselCode{{trIndex}}" disabled="true"></selectivity>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" >
											<label class="col-md-5 control-label"> Service </label>
											<div class="col-md-7">
												<selectivity list="sectorList" property="row.sectorCode"
													id="sectorCode{{trIndex}}" disabled="true"></selectivity>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" >
											<label class="col-md-5 control-label"> Port </label>
											<div class="col-md-7">
												<selectivity list="portList" property="row.portCode"
													id="portCode{{trIndex}}" disabled="true"></selectivity>
											</div>
										</div>
										<div class="col-sm-2 padding-top-5" >
											<label class="col-md-5 control-label"> Port.Seq </label>
											<div class="col-md-7">
												<input type="text" class="form-control input-sm"
													id="PortSequence{{trIndex}}" ng-model="row.portSequence"
													name="PortSequence" disabled="true" />
											</div>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
					</table>
					<div class="row">
						<div class="col-sm-12">
							<div class="form-group pull-right">
								<label class="col-md-4 control-label">Total </label>
								<div class="col-md-2" id="totals">
									<input type="text" class="form-control input-sm text-right"
										id="totaltcDebit" ng-model="totaltcDebit" readonly>
								</div>
								<div class="col-md-2" id="totals">
									<input type="text" class="form-control input-sm text-right"
										id="totalbcDebit" ng-model="totalbcDebit" readonly>
								</div>
								<div class="col-md-2" id="totals">
									<input type="text" class="form-control input-sm text-right"
										id="totaltcCredit" ng-model="totaltcCredit" readonly>
								</div>
								<div class="col-md-2" id="totals">
									<input type="text" class="form-control input-sm text-right"
										id="totalbcCredit" ng-model="totalbcCredit" readonly>
								</div>
							</div>
						</div>	
						<!-- /col-sm-12 -->
					</div>
					<!-- /row -->

					<div class="row">
						<div class="col-md-12">
							<div class="form-actions">
								<security:authorize access="hasRole('F0015_${advice}')">
									<button ng-model=	"add" class="btn btn-success ng-scope"
										type="button" class="btn btn-success"
										ng-click="saveDraft(journalVoucherForm,popUpJV,popUpJV.tables)">
										<i class="fa fa-save"></i>Save as Draft
									</button>
								</security:authorize>
								<button class="btn btn-danger" ng-click="closePOPUP()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>

								<!--        	ng-if = "draft == false" -->
							</div>
							<!-- /form-actions -->
						</div>
						<!-- /col-sm-12 -->
					</div>
					<!-- /row -->
				</div>
				<!-- /table-responsive -->
			</form>
		</div>
	</div>
</div>