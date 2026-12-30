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
									<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorName}}</label>
								</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">Address<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorAddress}}</label>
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

														<label class="col-md-6 text-left control-label">
										{{vendorMaster.countryId}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Fax<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorFaxNumber}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">E-Mail<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorEmail}}</label>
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
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.currencyCode}}</label>

													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Contact
														Person <span style="color: red;"></span>
													</label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorContactPerson}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Tel No<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorContatcTelephno}}</label>
													</div>
												</div>
											</div>
											<div class="col-lg-6">
												<div class="form-group">
													<label class="col-md-4 control-label">Short Name<span
														style="color: red;"> *</span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorShortName}}</label>
													</div>
												</div>

												<div class="form-group">
													<label class="col-md-4 control-label">Address1<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorAddress1}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Tel-Office No<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorOfficTelephno}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Telex Name<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.telexNo}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Cr-Limit(USD)<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorCreditLimit}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Exchange Rate<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.exchangrRate}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Contact
														Person Email<span style="color: red;"></span>
													</label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorContactEmail}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">Fax No<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorContactFaxNumber}}</label>
													</div>
												</div>
												<div class="form-group">
													<label class="col-md-4 control-label">VAT Reg. No.<span
														style="color: red;"></span></label>
													<div class="col-md-6">
														<label class="col-md-6 text-left control-label">
										{{vendorMaster.vatNo}}</label>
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
																	ng-model="vendorMaster.vendorType"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i> Vendor
																</label>
															</div>
														</div>
														<div class="col-md-2">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="slotOperator"
																	ng-model="vendorMaster.slotOperator"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i>

																</label> <span class="control-label">Slot Operator</span>
															</div>

														</div>
														<div class="col-md-2">
															<div class="checkbox"
																style="width: 72px; margin-left: -70px;">
																<label class="i-checks"> <input type="checkbox"
																	name="subSlot" ng-model="vendorMaster.subSlot"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i>

																</label> <span class="control-label">Sub Slot</span>
															</div>

														</div>

														<div class="col-md-2" style="margin-left: -176px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="vesselOperator"
																	ng-model="vendorMaster.vesselOperator"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i>
																</label> <span class="control-label">Vessel Operator</span>
															</div>

														</div>
														<div class="col-md-2" style="margin-left: -56px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="jvPartner"
																	ng-model="vendorMaster.jvPartner"
																	class="input-sm"
																	ng-change="openJvCheckList(vendorMaster.jvPartner)"
																	data-ng-true-value="'Y'" data-ng-false-value="'N'" />
																	<i></i>
																</label> <span class="control-label">JV Partner</span>
															</div>
														</div>
														<div class="col-md-2" style="margin-left: -56px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="servicePartner"
																	ng-model="vendorMaster.servicePartner"
																	class="input-sm" data-ng-true-value="'Y'"
																	data-ng-false-value="'N'" /> <i></i></label> <span
																	class="control-label">Service Partner</span>
															</div>
														</div>
														<div class="col-md-2" style="margin-left: 233px;">
															<div class="checkbox">
																<label class="i-checks"> <input type="checkbox"
																	name="agent" ng-model="vendorMaster.agent"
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
																ng-model="vendorMaster.jvTypeShareRVC"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i> Share of RVC
															</label>
														</div>
													</div>
													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="jvTypeSlotSwap"
																ng-model="vendorMaster.jvTypeSlotSwap"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>Slot Swap

															</label>
														</div>
													</div>
													<div class="col-md-2">
														<div class="checkbox">
															<label class="i-checks"> <input type="checkbox"
																name="jvTypeCost"
																ng-model="vendorMaster.jvTypeCost"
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
																ng-model="vendorMaster.jvTypeDeadFreight"
																class="input-sm"
																ng-change="openJvCheckList(vendorMaster.jvPartner)"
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
																ng-model="vendorMaster.vendorActive"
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
																ng-model="vendorMaster.bunkerSupplier"
																class="input-sm" data-ng-true-value="'Y'"
																data-ng-false-value="'N'" /> <i></i>

															</label>
														</div>
													</div>

												</div>

                                                <div class="col-lg-6">
													<div class="form-group">
														<label class="col-md-4 control-label"> Created By
														</label>
														<div class="col-md-4">
															<label class="col-md-12 control-label"
																style="text-align: left;">{{vendorMaster.createdBy}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label"> Created
															Date </label>
														<div class="col-md-4">
															<label class="col-md-12 control-label"
																style="text-align: left;">{{vendorMaster.createdDate}}</label>
														</div>
													</div>
												</div>
												
												<div class="col-lg-6">
													<div class="form-group">
														<label class="col-md-4 control-label"> Modified By
														</label>
														<div class="col-md-4">
															<label class="col-md-12 control-label"
																style="text-align: left;">{{vendorMaster.modifiedBy}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label"> Modified
															Date </label>
														<div class="col-md-4">
															<label class="col-md-12 control-label"
																style="text-align: left;">{{vendorMaster.modifiedDate}}</label>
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
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorCreditPeriod}}</label>
														</div>
														 <div class="col-md-2">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorCreditPeriodType}}</label>
														</div> 



														<label class="col-md-3 control-label">Amount</label>
														<div class="col-md-1">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorCreditAmtType}}</label>
														</div>
														<div class="col-md-2">
															<!-- <select class="form-control input-sm"  name="vendorCreditAmtType" ng-model="vendorMasterObject.vendorCreditAmtType" ng-options="currencyValues.currencyCode as currencyValues.currencyCode  for currencyValues in CurrencyList">
														<option value="" selected="selected">Select</option>
														</select> -->
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.vendorCreditAmount}}</label>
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
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.beneBankAcctNumber}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Benificiary's
															Address<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.beneAddress}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank A/C No <span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.corressBankAccountNumner}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank A/C Address<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.corressBankAccountAddr}}</label>
														</div>
													</div>
												</div>
												<div class="col-lg-6" style="padding-top: 40px">
													<div class="form-group">
														<label class="col-md-4 control-label">Benificiary's
															Bank Name<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.beneBankAcctName}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Benificiary's
															Swift Code<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.beneSwiftCode}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank A/C Name<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.corressBankAccountName}}</label>
														</div>
													</div>
													<div class="form-group">
														<label class="col-md-4 control-label">Correspondent
															Bank Swift Code<span style="color: red;"></span>
														</label>
														<div class="col-md-6">
															<label class="col-md-6 text-left control-label">
										{{vendorMaster.corressBankSwiftCode}}</label>

														</div>
														<div class="form-group">
										<label class="col-md-4 control-label bold">Attached
											Files</label>
										<div class=""
											ng-repeat="(tIndex, filelist) in vendorMaster.fileList">
											<a id="tbnewExport{{$index}}" style="display: none"
												href="reportFile/Vendor/{{filelist.vendorCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a> {{$index+1}} ) <a
												href="reportFile/Vendor/{{filelist.vendorCode}}/{{filelist.filename}}"
												download="{{filelist.filename}}" style="color: green">{{filelist.filename}}</a>
											<br>
											
										</div>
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
											<!-- <button class="btn btn-success" type="submit"
												ng-click="save(vendormasterform,vendorMasterObject)"
												ng-if="!isvalidation.isEdit">

												<i class="fa fa-save"></i> Save
											</button> -->

											<!-- <button class="btn btn-success" type="submit"
												ng-if="isvalidation.isEdit"
												ng-click="save(vendormasterform,vendorMasterObject)">
 -->
											<!-- 	<i class="fa fa-save"></i> Update
											</button>
											<button class="btn btn-info" ng-click="vendorReset()"
												type="button">
												<i class="fa fa-undo"></i> Reset
											</button> -->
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