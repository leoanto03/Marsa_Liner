<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md" style="height: 200px;">
	<div class="panel-body padding-0">
		<legend>Other Credits</legend>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12 ">
						<label class="col-md-5 control-label line-height-30 text-right">Account
							Head<span style="color: red;"> *</span>
						</label>
						<div class="col-md-4">
							<selectivity list="accountList"
								property="mdaAccounting.description" id="description"
								object="account" ng-model="mdaAccounting.description"
								name="accountHeadCode"></selectivity>

						</div>
					</div>
					<div ng-if="view">
						<div class="row">
							<div class="col-sm-12 col-md-12 col-lg-12 ">
								<label class="col-md-5 control-label line-height-30 text-right">Sub
									Account Head<span style="color: red;"> *</span>
								</label>
								<div class="col-md-4">
									<selectivity list="subAccountCodeList"
										property="mdaAccounting.subaccountHeadCode"
										id="subaccountHeadCode" object="account"
										ng-model="mdaAccounting.subaccountHeadCode"
										name="subaccountHeadCode"></selectivity>

								</div>
							</div>
						</div>

<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Currency<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<selectivity list="currencyList" 
														id="vendorCurrencyCod" object="vendorCurrencyCode"
														name="vendorCurrencyCode"
														friendly-name="vendorCurrencyCode"
														ng-model="mdaAccounting.vendorCurrencyCode" property="mdaAccounting.vendorCurrencyCode"
													 disabled="true"></selectivity>




			</div>   
   		 </div>
		</div>

<div class="row">
     	<div class="col-sm-12 col-md-12 col-lg-12 ">
			<label class="col-md-5 control-label line-height-30 text-right">Exchange Rate<span style="color:red;"> *</span></label>
			<div class="col-md-5">
			<input type="text" class="form-control input-sm text-left"
														id="exgRate" ng-model="mdaAccounting.exgRate"
														ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
														name="exgRate" ng-blur="amountCalculationexchange(mdaAccounting.exgRate)"
														friendly-name="Exchange Rate" >




			</div>   
   		 </div>
		</div>


					</div>
					<div class="col-sm-12 col-md-12 col-lg-12 ">
						<label class="col-md-5 control-label line-height-30 text-right">Approval
							Date<span style="color: red;"> *</span>
						</label>
						<div class="col-md-4">
							<div class="input-group input-append date"
								id="invoiceApprovedDate">
								<input type="text" class="form-control input-sm"
									name="approveDate" id="approvedDate"
									ng-model="mdaAccounting.approveDate" placeholder='dd/mm/yyyy' disabled = "true" />
								<span class="input-group-addon add-on"> <span
									class="glyphicon glyphicon-calendar"></span>
								</span>
							</div>
						</div>
					</div>


					<!-- ADDED BY SUGAND -->
					<!--<div class="col-sm-12 col-md-12 col-lg-12 ">
		<label class="col-md-5 control-label line-height-30 text-right">Approval Voyage<span style="color:red;"> *</span></label>
		<div class="col-md-4">
			

<select id="voyageNo" multiple="multiple" name="voyageNo"
										ng-model="mdaAccounting.voyageNo"
										ng-options="option.id for option in voyageList"
										data-dropdownmultiselect ng-change="clearSequence()">
										<option data-ng-repeat="option in voyageList"
											value="{{getOptionId(option)}}"
											data-ng-bind-template="{{option.id}}"></option>
									</select>

		</div>   
    </div>-->

					<div class="col-sm-12 col-md-12 col-lg-12 ">
						<label class="col-md-5 control-label line-height-30 text-right">Approval
							Narration</label>
						<div class="col-md-4">
							<textarea id="narration" ng-model="mdaAccounting.narration"
								name="narration" friendly-name="narration" validation="required"
								class="custom-scroll width_100" rows="1"></textarea>
						</div>
					</div>



					<div class="col-sm-12 col-md-12 col-lg-12 ">
						<table class="table table-striped b-t b-light">
							<thead>
								<tr>
									<th colspan=1 class="width_1"></th>

									<th colspan=1 class=" width_8 text-center">Voyage <span
										style="color: red;">*</span></th>
									<th colspan=1 class=" width_8 text-center">TC Amount<span
										style="color: red;">*</span></th>
									<th colspan=1 class=" width_8 text-center">BC Amount<span
										style="color: red;">*</span></th>
								</tr>
							</thead>
							<tbody ng-repeat="(trIndex, row) in voyageamountrows">
								<tr>

									<td><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select"><i></i></label></td>


									<td>
										<div class="row">
											<div class="col-xs-12">

												<selectivity list="voyageList" property="row.voyageNo"
													id="voyageNo{{trIndex}}" ng-model="row.voyageNo"
													name="voyageNo{{trIndex}}"
													friendly-name="{{ 'Row' + $index + '(Voyage No)'}}"></selectivity>

											</div>
										</div>
									</td>

									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm"
													id="tcAmount{{trIndex}}"
													ng-model="row.otherCreditsTCAmount" name="tcAmount"
													validation="required"
													friendly-name="{{ 'Row' + $index + '(TC Amount)'}}">
											</div>
										</div>
									</td>


									<td>
										<div class="row">
											<div class="col-xs-12">
												<input type="text" class="form-control input-sm"
													id="bcAmount{{trIndex}}"
													ng-model="row.otherCreditsBCAmount" name="bcAmount"
													validation="required"
													friendly-name="{{ 'Row' + $index + '(BC Amount)'}}">
											</div>
										</div>
									</td>


								</tr>
							</tbody>
						</table>
					</div>
					<div class="padding-right-5">
						<div class="col-md-4">
							<button ng-click="addRow(voyageamountrows)"
								class="btn btn-sm btn-info" tooltip="Add Row" type="button">
								<i class="fa fa-plus"></i>
							</button>
							<button ng-click="removeRow(voyageamountrows)"
								class="btn btn-sm btn-danger" type="button" tooltip="Delete">
								<i class="fa  fa-trash-o"></i>
							</button>
						</div>
					</div>
					<button class="btn btn-info" align="right" type="button"
						id="approveBtn" ng-click="confirmDialogOCRNew()"
						style="margin-left: 325px;">OK</button>
					<button class="btn btn-danger" align="right"
						ng-click="cancel()">Cancel</button>
				</div>
			
		</div>
	</div>
	