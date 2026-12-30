<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-form">
			<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <div class="panel-heading panel-heading-form font-bold">		
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.finance.controlScreen">Control Screen</a></li>
				<li><a
					x-ui-sref="app.finance.controlscreen.vendormaster">Vendor Master
						List</a></li>
				<li ng-if="!isvalidation.isEdit"><a
					x-ui-sref="">Add</a></li>
					<li ng-if="isvalidation.isEdit"><a
		F			x-ui-sref="">Edit</a></li>
			</ol> -->
		</div>
		<div class="panel-body">

			<section widget-grid id="widget-grid">
				<div class="row">
					<article class="col-sm-12">
						<div class="panel-body">
							<form class="form-horizontal" name="vendormasterform" novalidate
								method="post">
								<div class="row">
									<div class="col-lg-12">
										<div class="col-lg-12">
											<div class="col-lg-6">
												<div class="form-group">
													<label class="col-md-4 control-label">Vendor<span
														style="color: red;"> *</span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															id="txtVendorName" name="Vendor Name"
															ng-model="vendorMasterObject.vendorName"
															validation="required" friendly-name="Vendor Name"
															form-name="vendormasterform"
															typeahead="ac.vendorName as ac.vendorName for ac in vendorList| filter:$viewValue |limitTo:10 | concatVendorName:$viewValue"
															typeahead-min-length='1'
															typeahead-input-formatter="fetchSelectedVendorName($model,vendorMasterObject)"
															ng-disabled=" ((vendorMasterObject.vendorCode!=undefined && vendorMasterObject.vendorCode!=null && vendorMasterObject.vendorCode !='') ?true:disabled) && (userId !='M001')" 
															maxlength="64" />
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">Address<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<textarea rows="2" cols="35" name="vendorAddress"
															class="form-control input-sm resize-vertical"
															ng-model="vendorMasterObject.vendorAddress"
															maxlength="250"></textarea>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Country<span
														style="color: red;"> *</span></label>
													<div class="col-md-6">
														<!-- <select class="form-control input-sm" name="countryId"
														ng-model="vendorMasterObject.countryId"
														ng-options="countryValues.countryId as countryValues.countryName  for countryValues in countryList">
														<option value="" selected="selected">Select</option>
													</select> -->

														<selectivity list="countryList" id="countryId"
															name="Country" property="vendorMasterObject.countryId"
															ng-model="vendorMasterObject.countryId"
															friendly-name="Country" validation="required"
															form-name="vendormasterform"></selectivity>

													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Fax<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorFaxNumber"
															ng-model="vendorMasterObject.vendorFaxNumber"
															maxlength="100">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">E-Mail<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorEmail"
															ng-model="vendorMasterObject.vendorEmail" maxlength="600">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Currency<span
														style="color: red;"> *</span></label>
													<div class="col-md-6">
														<!-- <select class="form-control input-sm" name="currencyCode"
															ng-model="vendorMasterObject.currencyCode"
															ng-options="currencyValues.currencyCode as currencyValues.currencyName  for currencyValues in CurrencyList" ng-change="getExchangeRate(vendorMasterObject.currencyCode)">
															<option value="" selected="selected">Select</option>
														</select> -->
														<selectivity list="CurrencyList" id="currencyCode"
															name="Currency"
															property="vendorMasterObject.currencyCode"
															ng-model="vendorMasterObject.currencyCode"
															validation="required" friendly-name="Currency"
															form-name="vendormasterform"></selectivity>

													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Contact
														Person <span style="color: red;"></span>
													</label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorContactPerson"
															ng-model="vendorMasterObject.vendorContactPerson"
															maxlength="50">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Tel No<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorContatcTelephno"
															ng-model="vendorMasterObject.vendorContatcTelephno"
															maxlength="25">
													</div>
												</div>
											</div>
											<div class="col-lg-6">
												<div class="form-group">
													<label class="col-md-4 control-label">Short Name<span
														style="color: red;"> *</span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorShortName" maxlength="5"
															validation="required" friendly-name="Vendor Short Name"
															data-ng-model="vendorMasterObject.vendorShortName"
															ng-disabled=" ((vendorMasterObject.vendorCode!=undefined && vendorMasterObject.vendorCode!=null && vendorMasterObject.vendorCode !='') ?true:disabled)"
															maxlength="20">
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">Address1<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<textarea rows="2" cols="35" name="vendorAddress1"
															class="form-control input-sm resize-vertical"
															ng-model="vendorMasterObject.vendorAddress1"
															maxlength="250"></textarea>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Tel-Office No<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorOfficTelephno"
															ng-model="vendorMasterObject.vendorOfficTelephno"
															maxlength="100">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Telex Name<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="telexNo" ng-model="vendorMasterObject.telexNo"
															maxlength="25">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Cr-Limit(USD)<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorCreditLimit"
															ng-model="vendorMasterObject.vendorCreditLimit">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Exchange Rate<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text"
															class="form-control input-sm text-right"
															name="exchangeRate"
															ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
															ng-model="vendorMasterObject.exchangeRate">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Contact
														Person Email<span style="color: red;"></span>
													</label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorContactEmail"
															ng-model="vendorMasterObject.vendorContactEmail"
															maxlength="600">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Fax No<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="vendorContactFaxNumber"
															ng-model="vendorMasterObject.vendorContactFaxNumber"
															maxlength="25">
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label"> VAT Reg. No.
													</label>
													<div class="col-md-6">
														<input type="text" class="form-control input-sm"
															name="VAT No" id="vatNo"
															ng-model="vendorMasterObject.vatNo" maxlength="20">
													</div>
												</div>
											</div>

											<div class="col-sm-12">
												<div class="row">
													<div class="form-group">
														<label class="col-md-2 control-label">Type</label>

														<div class="col-md-1">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="vendorType"
																	ng-model="vendorMasterObject.vendorType"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i> Vendor
																</label>
															</div>
														</div>
														<div class="col-md-2">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="slotOperator"
																	ng-model="vendorMasterObject.slotOperator"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i>

																</label> <span class="control-label">Slot Operator</span>
															</div>

														</div>
														<div class="col-md-2">
															<div class="checkbox"
																style="width: 72px; margin-left: -70px;">
																<label class="i-checks"> <input type="checkbox"
																	name="subSlot" ng-model="vendorMasterObject.subSlot"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i>

																</label> <span class="control-label">Sub Slot</span>
															</div>

														</div>

														<div class="col-md-2" style="margin-left: -176px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="vesselOperator"
																	ng-model="vendorMasterObject.vesselOperator"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i>
																</label> <span class="control-label">Vessel Operator</span>
															</div>

														</div>
														<div class="col-md-2" style="margin-left: -56px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="jvPartner"
																	ng-model="vendorMasterObject.jvPartner"
																	class="input-sm"
																	ng-change="openJvCheckList(vendorMasterObject.jvPartner)"
																	data-ng-true-value="'Y'" data-ng-false-value="'N'" />
																	<i></i>
																</label> <span class="control-label">JV Partner</span>
															</div>
														</div>
														<div class="col-md-2" style="margin-left: -56px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="servicePartner"
																	ng-model="vendorMasterObject.servicePartner"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i></label> <span
																	class="control-label">Service Partner</span>
															</div>
														</div>
														<div class="col-md-2" style="margin-left: -56px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="agent" ng-model="vendorMasterObject.agent"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i></label> <span
																	class="control-label">Agent</span>
															</div>
														</div>
													</div>
												</div>
											</div>
											<div class="col-sm-12" ng-if=jvvalidation.openJvCheck>
												<div class="row">
													<label class="col-md-2 control-label">JV Type</label>

													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="jvTypeShareRVC"
																ng-model="vendorMasterObject.jvTypeShareRVC"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i> Share of RVC
															</label>
														</div>
													</div>
													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="jvTypeSlotSwap"
																ng-model="vendorMasterObject.jvTypeSlotSwap"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>Slot Swap

															</label>
														</div>
													</div>
													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="jvTypeCost"
																ng-model="vendorMasterObject.jvTypeCost"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>Cost / Revenue /
																Space Sharing
															</label>
														</div>
													</div>
													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="jvTypeDeadFreight"
																ng-model="vendorMasterObject.jvTypeDeadFreight"
																class="input-sm"
																ng-change="openJvCheckList(vendorMasterObject.jvPartner)"
																data-ng-true-value="'Y'" data-ng-false-value="'N'" /> <i></i>Dead
																Freight
															</label>
														</div>
													</div>
												</div>
											</div>
											<div class="col-sm-12">
												<div class="row">
													<label class="col-md-2 control-label">Active</label>

													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="vendorActive"
																ng-model="vendorMasterObject.vendorActive"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>
															</label>
														</div>
													</div>
													<div class="col-md-offset-6">
														<label class="col-md-4 control-label"> Bunker
															Supplier</label>
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="bunkerSupplier"
																ng-model="vendorMasterObject.bunkerSupplier"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>

															</label>
														</div>
													</div>

												</div>
												
												
											</div>
											
											<div class="col-sm-12">
												<div class="row">
													<label class="col-md-2 control-label">Related Party</label>

													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="relatedParty"
																ng-model="vendorMasterObject.relatedParty"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>
															</label>
														</div>
													</div>
													
												</div>
												
												
											</div>											

											<div class="col-sm-12">
												<h4>
													<b>Credit Terms</b>
												</h4>
												<div class="col-sm-12">
													<div class="row">
														<label class="col-md-2 control-label">Period <span
															style="color: red;"> *</span></label>
														<div class="col-md-1">
															<input type="text" class="form-control  input-sm"
																name="vendorCreditPeriod" validation="required"
																friendly-name="Vendor Credit Period"
																ng-model="vendorMasterObject.vendorCreditPeriod">
														</div>
														<div class="col-md-2">
															<select class="form-control input-sm"
																name="vendorCreditPeriodType" validation="required"
																friendly-name="Vendor Credit Period Type"
																ng-model="vendorMasterObject.vendorCreditPeriodType">
																<option value="" selected="selected">Select</option>
																<option value="Days">Days</option>
																<option value="Months">Months</option>
															</select>
														</div>



														<label class="col-md-3 control-label">Amount</label>
														<div class="col-md-1">
															<input type="text"
																class="form-control input-sm text-right"
																name="vendorCreditAmount"
																ng-model="vendorMasterObject.vendorCreditAmount"
																validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=Amount Should be 2 digit"
																step="0.01" friendly-name="Amount">
														</div>
														<div class="col-md-2">
															<!-- <select class="form-control input-sm"  name="vendorCreditAmtType" ng-model="vendorMasterObject.vendorCreditAmtType" ng-options="currencyValues.currencyCode as currencyValues.currencyCode  for currencyValues in CurrencyList">
														<option value="" selected="selected">Select</option>
														</select> -->
															<selectivity list="CurrencyList"
																property="vendorMasterObject.vendorCreditAmtType"
																id="vendorCreditAmtType"></selectivity>
														</div>
													</div>
												</div>
											</div>
											<div class="col-lg-12">
												<div class="col-lg-6">
													<h4>
														<b>Remittance Detail's</b>
													</h4>
													<div class="form-group">
														<label class="col-md-4 control-label">Benificiary's
															Bank A/C No<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<input type="text" class="form-control input-sm"
																name="beneBankAcctNumber"
																ng-model="vendorMasterObject.beneBankAcctNumber">
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Benificiary's
															Address<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<textarea rows="2" cols="35" name="beneAddress"
																class="form-control input-sm resize-vertical"
																ng-model="vendorMasterObject.beneAddress"></textarea>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank A/C No <span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<input type="text" class="form-control input-sm"
																name="corressBankAccountNumber"
																ng-model="vendorMasterObject.corressBankAccountNumber"
																maxlength="50">
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank A/C Address<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<textarea rows="2" cols="35"
																name="corressBankAccountAddr"
																class="form-control input-sm resize-vertical"
																ng-model="vendorMasterObject.corressBankAccountAddr"
																maxlength="250"></textarea>
														</div>
													</div>
												</div>
												<div class="col-lg-6" style="padding-top: 40px">
													<div class="form-group">
														<label class="col-md-4 control-label">Benificiary's
															Bank Name<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<input type="text" class="form-control input-sm"
																name="beneBankAcctName"
																ng-model="vendorMasterObject.beneBankAcctName"
																maxlength="50">
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Benificiary's
															Swift Code<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<input type="text" class="form-control input-sm"
																name="beneSwiftCode"
																ng-model="vendorMasterObject.beneSwiftCode"
																maxlength="50">
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank A/C Name<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<input type="text" class="form-control input-sm"
																name="corressBankAccountName"
																ng-model="vendorMasterObject.corressBankAccountName"
																maxlength="50">
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank Swift Code<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<input type="text" class="form-control input-sm"
																name="corressBankSwiftCode"
																ng-model="vendorMasterObject.corressBankSwiftCode"
																maxlength="50">

														</div>
													</div>
													
													<div class="form-group">
										<label class="col-md-4 control-label">File Upload</label>
										<div class="col-md-6">
											<div class="input-group">
												<input type="file" class="form-control btn-primary"
													name="excelfile" ng-model="excelfile"
													onchange="angular.element(this).scope().uploadFile(this)" />

												<span class="input-group-btn ">
													<button class="btn btn-info input-sm" type="button"
														ng-click="adduploadfiles()" data-toggle="tooltip"
														title="Add File" form-name="vendormasterform">
														<i class="fa fa-plus"></i>
													</button>
												</span>
											</div>
										</div>
									</div>
									
									<div class="col-sm-12 col-md-12 col-lg-12c">
										<div class=""
											ng-repeat="($index,filelist) in vendorMasterObject.fileList">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="reportFile/Customer/{{filelist.vendorCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} ) <a
												href="reportFile/Customer/{{filelist.vendorCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
												
												<button class="btn btn-default input-sm" type="button" ng-if = "!editdata"
												ng-click="deleteuploadfiles(vendorMasterObject.vendorCode,filelist.filename,$index)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash" style="font-size: 24px; color: red"></i>
											</button>
										</div>
									</div>

												</div>
											</div>
										</div>
									</div>
								</div>
								<div class="form-actions">
									<div class="row">
										<div class="col-md-12">
											<button class="btn btn-success" type="submit"
												ng-click="save(vendormasterform,vendorMasterObject)"
												ng-if="!isvalidation.isEdit">

												<i class="fa fa-save"></i> Save
											</button>

											<button class="btn btn-success" type="submit"
												ng-if="isvalidation.isEdit"
												ng-click="save(vendormasterform,vendorMasterObject)">

												<i class="fa fa-save"></i> Update
											</button>
											<button class="btn btn-info" ng-click="vendorReset()"
												type="button">
												<i class="fa fa-undo"></i> Reset
											</button>
											<button class="btn btn-danger" ng-click="cancelVendor()"
												type="button">
												<i class="fa fa-close"></i> Cancel
											</button>
										</div>
									</div>
								</div>
							</form>
						</div>
					</article>
				</div>
			</section>
		</div>
	</div>
</div>