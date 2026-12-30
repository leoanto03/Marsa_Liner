<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<%@include file="/views/layout/panel-header-form.jsp"%>
				<input type="hidden" value="${form_code}" id="form_code_id">
				<div class="panel-body">
					<form name="lpoForm" class="form-horizontal" novalidate>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-12 col-lg-12">
								<div class="col-sm-4 col-md-4 col-lg-4">
									<fieldset>

										<div class="form-group">
											<label class="col-md-5 control-label"> Df Quote <span
												style="color: red;">*</span>
											</label>
											<div class="col-md-7"  >
												<selectivity list="quotationNoList" property="excData.quotation"
													ng-model="excData.quotation" id="quotationNo"
													name="quotationNo" validation="required"
													friendly-name="quotation" form-name="lpoForm"></selectivity>
											</div>

											<br> <br>

											<div class="form-group">
												<label for="inputPassword" class="control-label col-md-5">Excess
													Teus</label>
												<div class="col-md-6">
													<input rows="2" class="form-control" name="Description"
														ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
														ng-model="excData.description">
												</div>
											</div>
									</fieldset>
								</div>
								<div class="col-sm-4 col-md-4 col-lg-4">
									<fieldset>
										<div class="form-group">
											<label for="inputPassword" class="control-label col-md-5">Voyage
												<span style="color: red;">*</span>
											</label>

											<div class="col-md-7">
												<selectivity list="voyageList" disabled="true"
													property="excData.voyage" name="voyage" object="voyage">
											</div>

										</div>
										<div class="form-group">
											<label for="inputPassword" class="control-label col-md-5">Payer
												<span style="color: red;">*</span>
											</label>

											<div class="col-md-7">
												<selectivity list="payerList" disabled="true"
													property="excData.payercode" ng-model="excData.payercode"
													id="payercode" name="payercode" validation="required"
													friendly-name="Payer" form-name="lpoForm"></selectivity>
											</div>

										</div>

										<div class="form-group">
											<label for="inputPassword" class="control-label col-md-5">
												Currency <span style="color: red;">*</span>
											</label>

											<div class="col-md-7">
												<selectivity list="currencyList" disabled="true"
													property="excData.currency" name="Currency" id="currency"
													object="currency" validation="required"
													friendly-name="Currency" form-name="lpoForm"
													ng-model="excData.currency"></selectivity>
											</div>

										</div>
									</fieldset>
								</div>
								<div class="col-sm-4 col-md-4 col-lg-4">

									<div class="form-group">
										<label class="col-md-5 control-label">Customer<span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<selectivity list="customerList" disabled="true"
												property="excData.customercode"
												ng-model="excData.customercode" id="customercode"
												name="customercode" validation="required"
												friendly-name="Customer" form-name="lpoForm"></selectivity>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-5 control-label"> Exchange Rate <span
											style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<input type="text" class="form-control input-sm text-right"
												ng-model="excData.examount" name="examount"
												disabled="disabled"
												ng-blur="amountCalculation(excData.examount)"
												ng-keyup="calculateExchangeRateOnDtlTbl(row.exchangeRate,trIndex,row)"
												ng-blur="amountCalculationexchange(row.exchangeRate,trIndex,row)"
												validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
												step="0.01" friendly-name="BC Amount">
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
														ng-click="adduploadfiles()" data-toggle="tooltip"
														title="Add File" form-name="lpoForm">
														<i class="fa fa-plus"></i>
													</button>
												</span>
											</div>
										</div>
									</div>
									
									<div class="col-sm-12 col-md-12 col-lg-12c">
										<div class=""
											ng-repeat="($index,filelist) in excData.fileList">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="reportFile/Exrate/{{filelist.dfID}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} ) <a
												href="reportFile/Exrate/{{filelist.dfID}}/{{filelist.filename}}"
												download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename,$index)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
											<!-- <div ng-if="filelist.customerCode==''">
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
										</div> -->
										
										</div>
										
									</div>
									
									
									

								</div>
							</div>

						</div>
						<!-- /row -->
						<div class="table-responsive">
							<table class="table table-striped b-t b-light">
								<thead>
									<tr>
										<th colspan=1 class="width_1"></th>
										<!-- <th colspan=1 class="width_13 text-center">Sub Group</th> -->
										<th colspan=1 class="width_2 text-center visible-left">Sl
											No</th>
										<th colspan=1 class="width_13 text-center">Acc Head<span
											style="color: red;">*</span></th>
										<!-- <th colspan=1 class="width_13 text-center">Narration
											Code</th> -->
										<th colspan=1 class="width_13 text-center">Narration<span
											style="color: red;">*</span></th>
										<th colspan=1 class="width_8 text-center">BC
											Amount({{companyCurrency}})<span style="color: red;">*</span>
										</th>
										<th colspan=1 class="width_8 text-center">TC Amount<span
											style="color: red;">*</span></th>
									</tr>
								</thead>

								<tbody ng-repeat="(trIndex, row) in excData.excDetail">

									<tr>
										<td><label class="i-checks m-b-none"> <input
												type="checkbox" ng-model="row.select"><i></i></label></td>
										<td class="visible-left"><label ng-model="row.slNo"
											id="slNo{{$index}}" ng-bind="row.slNo"></label></td>
										<td><selectivity list="accountList"
												property="row.acchead" id="acchead{{trIndex}}"
												ng-model="row.acchead" name="acchead{{trIndex}}"
												validation="required"
												friendly-name="{{ 'Row' + $index + '(acchead)'}}"
												form-name="lpoForm"></selectivity></td>

										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm"
														id="shortDetails{{trIndex}}" ng-model="row.shortDetail"
														name="shortDetail" validation="required"
														friendly-name="{{ 'Row' + $index + '(Short Detail)'}}">
												</div>
											</div>
										</td>


										<td>
											<div class="row">
												<div class="col-xs-12">
													<input type="text" class="form-control input-sm text-right"
														id="bcAmount{{trIndex}}" ng-model="row.bcAmount"
														name="bcAmount{{trIndex}}"
														ng-blur="amountCalculationBCTable(row.bcAmount,trIndex,row)"
														validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
														step="0.01"
														friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
												</div>
											</div>
										</td>

<td>
											<div class="row">
												<div class="col-xs-12">
													<input disabled type="text" class="form-control input-sm text-right"
														id="tcAmount{{trIndex}}" ng-model="row.tcAmount"
														name="tcAmount{{trIndex}}"
														ng-keyup="amountCalculationTCTable(row.tcAmount,trIndex,row)"
														validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
														step="0.01"
														friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
												</div>
											</div>
										</td>
										
										</td>
								</tbody>

							</table>

							<div class="padding-right-5">
								<div class="col-md-4">
									<button ng-click="addRow(excData.excDetail)"
										class="btn btn-sm btn-info" tooltip="Add Row" ng-disabled=""
										type="button">
										<i class="fa fa-plus"></i>
									</button>
									<button ng-click="removeRow(excData.excDetail)"
										class="btn btn-sm btn-danger" type="button" tooltip="Delete">
										<i class="fa  fa-trash-o"></i>
									</button>
								</div>
								<div class="col-md-8">
									<div class="form-group">
										<label class="col-md-6 control-label">Total </label>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm text-right"
												ng-model="excData.totalBCAmount" readonly name="BC Total"
												placeholder="0.0">
										</div>
										<div class="col-md-3">
											<input type="text" class="form-control input-sm text-right"
												ng-model="excData.totalTCAmount" readonly name="TC Total"
												placeholder="0.0">
										</div>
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
												<button ng-model="add" class="btn btn-success" ng-if="!edit"
													class="btn btn-success" ng-click="onSubmit(excData)">
													<i class="fa fa-save"></i> Save
												</button>
												<button class="btn btn-success" ng-if="edit"
													ng-click="update()">
													<i class="fa fa-save"></i> Update
												</button>
												<button class="btn btn-danger" type="reset"
													class="btn btn-success" ng-click="cancel()">
													<i class="fa fa-close"></i> Cancel
												</button>
											</div>
										</div>
									</div>
									<!-- /form-actions -->
								</div>
							</div>
						</div>
						<!-- /row -->
				</div>
				<!-- /table-responsive -->
				</form>
			</div>
			<!-- /panel-body -->
		</div>
		<!-- /panel-default -->
	</div>
</div>
</div>