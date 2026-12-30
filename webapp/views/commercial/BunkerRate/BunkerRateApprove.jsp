
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="BunkerRateForm" novalidate>
				<!-- 				<ng-submit="save(BunkerRateDataForm,BunkerRateData,BunkerRateDataValidateData)"> -->
				<input type="hidden" ng-model="BunkerRateData.vendorCode">
				<input type="hidden" ng-model="BunkerRateData.vendorCurrCode">
				<input type="hidden" ng-model="BunkerRateData.vendorExgRate">


				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-6 col-md-4 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Supplier Name</label>
									<div class="col-md-4 inputGroupContainer">
										<selectivity list="supplierList" name="Supplier Name"
											property="BunkerRateData.supplierName" id="supplierCode"
											ng-model="BunkerRateData.supplierName" disabled="true"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel Name</label>
									<div class="col-md-4 inputGroupContainer">
										<input type="hidden" class="form-control input-sm"
											ng-model="BunkerRateData.vesselCode" ng-disabled="true" /> <input
											type="text" class="form-control input-sm"
											ng-model="BunkerRateData.vesselName" ng-disabled="true" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Nomination Date</label>
									<div class="col-md-4 inputGroupContainer">
										<input type="text" class="form-control input-sm" name="date"
											ng-model="BunkerRateData.qdate" placeholder="dd/mm/yyyy"
											value="{{BunkerRateData.qdate}}" id="bunkerDate"
											ng-disabled="viewDisable" />
										<!-- <span class="input-group-addon"> <span
								          class="glyphicon glyphicon-calendar"> </span>
								         </span> -->
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Port <span
										style="color: red;">*</span></label>
									<div class="col-md-4 inputGroupContainer">
										<selectivity list="polList" validation="required"
											friendly-name="Port" name="Port" form-name="BunkerRateForm"
											property="bunkerApprove.pol" ng-model="bunkerApprove.pol"
											id="pol" disabled="isDraftorApprove"></selectivity>

									</div>
								</div>
								<div class="form-group" data-ng-show="isDraftorApprove">
									<label class="col-md-4 control-label"> Supply From Date
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-4 inputGroupContainer">

										<input type="text" class="form-control input-sm"
											name="Supply Date" ng-model="bunkerApprove.supplyDate"
											placeholder="dd/mm/yyyy" value="{{bunkerApprove.supplyDate}}"
											id="supplyDate1" disabled />
										<!-- <span class="input-group-addon"> <span
								          class="glyphicon glyphicon-calendar"> </span>
								         </span> -->

									</div>
								</div>
								<div class="form-group" data-ng-show="!isDraftorApprove">
									<label class="col-md-4 control-label"> Supply From Date
										<span style="color: red;">*</span>
									</label>
									<div class="col-md-4 inputGroupContainer">
										<div class='input-group date datetimepick'>
											<input type="text" class="form-control input-sm"
												name="Supply Date" ng-model="bunkerApprove.supplyDate"
												placeholder="dd/mm/yyyy"
												value="{{bunkerApprove.supplyDate}}" id="supplyDate" />
											<span class="input-group-addon"> <span
												class="glyphicon glyphicon-calendar"> </span>
											</span>
										</div>
									</div>
								</div>

							</div>
							<div class="col-sm-6 col-md-4 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Bunker Request
										No</label>
									<div class="col-md-4 inputGroupContainer">
										<!-- <selectivity list="bunkerList" name="Bunker Request No" property="BunkerRateData.bunkerRequestNo" 
										ng-model="BunkerRateData.bunkerRequestNo" id="bunkerRequest" disabled="true" ng-if="!isDraftorApprove"></selectivity> -->
										<input type="text" class="form-control input-sm"
											ng-model="BunkerRateData.bunkerRequestNo" ng-disabled="true" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Voyage</label>
									<div class="col-md-4 inputGroupContainer">
										<input type="text" class="form-control input-sm"
											ng-model="BunkerRateData.voyage" ng-disabled="true" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> File Upload </label>
									<div class="col-md-4 inputGroupContainer">

										<div class="form-control input-sm"
											style="height: auto; background: #f5f5f5; cursor: not-allowed;">

											<div ng-repeat="f in BunkerRateData.files track by $index">
												{{f.filename}}</div>

										</div>

									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Office/Company <span
										style="color: red;">*</span></label>
									<div class="col-md-4 inputGroupContainer">
										<selectivity list="locationList" name="Location"
											property="bunkerApprove.companyLocation"
											ng-model="bunkerApprove.companyLocation" id="txtLocation"
											friendly-name="Location" name="Location"
											form-name="BunkerRateForm" disabled="true"
											validation="required"></selectivity>

									</div>
								</div>
								<!-- <div class="form-group" data-ng-if="isDraftorApprove">
									<label class="col-md-4 control-label"> Surveyor Name </label>
									<div class="col-md-4 inputGroupContainer">
										<selectivity list="surveyorList" name="Surveyor Name" ng-model="bunkerApprove.surveyor" id="surveyor"></selectivity>	
									</div>
								</div> -->
								<div class="form-group" data-ng-show="isDraftorApprove">
									<label class="col-md-4 control-label"> To Date <span
										style="color: red;">*</span></label>
									<div class="col-md-4 inputGroupContainer">

										<input type="text" class="form-control input-sm"
											name="Supply To Date1" ng-model="bunkerApprove.supplyToDate"
											placeholder="dd/mm/yyyy"
											value="{{bunkerApprove.supplyToDate}}" id="supplyToDate1"
											disabled />
										<!-- <span class="input-group-addon"> <span
								          class="glyphicon glyphicon-calendar"> </span>
								         </span> -->

									</div>
								</div>
								<div class="form-group" data-ng-show="!isDraftorApprove">
									<label class="col-md-4 control-label"> Supply To Date <span
										style="color: red;">*</span></label>
									<div class="col-md-4 inputGroupContainer">
										<div class='input-group date datetimepick'>
											<input type="text" class="form-control input-sm"
												name="Supply To Date"
												data-ng-model="bunkerApprove.supplyToDate"
												placeholder="dd/mm/yyyy"
												value="{{bunkerApprove.supplyToDate}}" id="supplyToDate" />
											<span class="input-group-addon"> <span
												class="glyphicon glyphicon-calendar"> </span>
											</span>
										</div>
									</div>
								</div>
							</div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-12 col-lg-8 col-lg-offset-2">
						<fieldset class="b-a width_100" ng-disabled="viewDisable">
							<legend class="width_20 padding-left-10 b-a"
								style="margin-left: 5%; font-weight: 600">Fuel Type </legend>

							<div class="col-sm-12 col-md-12 col-lg-12 ">
								<div class="col-sm-6 col-md-6 col-lg-6 ">
									<div class="form-group">
										<label class="col-md-4 col-md-offset-3 control-label">
											<b>Fuel Qty</b>
										</label>
									</div>


									<div class="form-group">
										<label class="col-md-4 control-label"> Fuel Oil(HS)</label>
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="fuelQty" placeholder="0.00" id="fuelQty"
												ng-model="BunkerRateData.fuelQty | number:4 "
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class=" add-on"></span>

										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label"> Gas Oil</label>
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="gasQty" placeholder="0.00" id="gasQty"
												ng-model="BunkerRateData.gasQty | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on "></span>
										</div>
									</div>

<!-- 									<div class="form-group"> -->
<!-- 										<label class="col-md-4 control-label"> Fuel Oil(HS)</label> -->
<!-- 										<div class="col-md-8 inputGroupContainer"> -->

<!-- 											<input type="text" class="form-control text-right input-sm" -->
<!-- 												name="fuelOilHs" placeholder="0.00" id="fuelOilHs" -->
<!-- 												ng-model="BunkerRateData.fuelOilHs" -->
<!-- 												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span -->
<!-- 												class="add-on "></span> -->
<!-- 										</div> -->
<!-- 									</div> -->
								<!-- 	<div class="form-group">
										<label class="col-md-4 control-label"> Fuel Oil(LS)</label>
										<div class="col-md-8 inputGroupContainer">

											<input type="text" class="form-control text-right input-sm"
												name="fuelOilLs" placeholder="0.00" id="fuelOilLs"
												ng-model="BunkerRateData.fuelOilLs"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on "></span>
										</div>
									</div> -->

									<div class="form-group">
										<label class="col-md-4 control-label"> Fuel Oil(VLS)</label>
										<div class="col-md-8 inputGroupContainer">

											<input type="text" class="form-control text-right input-sm"
												name="fuelOilVlsRate" placeholder="0.00" id="fuelOilVlsRate"
												ng-model="BunkerRateData.fuelOilVlsRate"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on "></span>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label"> LS MGO</label>
										<div class="col-md-8 inputGroupContainer">

											<input type="text" class="form-control text-right input-sm"
												name="lsMgoRate" placeholder="0.00" id="lsMgoRate"
												ng-model="BunkerRateData.lsMgoRate"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on "></span>
										</div>
									</div>

									<div class="form-group">
										<label class="col-md-4 control-label"> Fuel Oil(ULS)</label>
										<div class="col-md-8 inputGroupContainer">

											<input type="text" class="form-control text-right input-sm"
												name="fuelOilUlsRate" placeholder="0.00" id="fuelOilUlsRate"
												ng-model="BunkerRateData.fuelOilUlsRate"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on "></span>
										</div>
									</div>
									
									<div class="form-group">
										<label class="col-md-4 control-label"> Barging Fee</label>
										<div class="col-md-8 inputGroupContainer">

											<input type="text" class="form-control text-right input-sm"
												name="bargingFeeQty" placeholder="0.00" id="bargingFeeQty"
												ng-model="BunkerRateData.bargingQty"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on "></span>
										</div>
									</div>
									<div class="form-group">
										<label class="col-md-4 control-label"> Miscellaneous</label>
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="miscellaneousQty" id="miscellaneousQty"
												placeholder="0.00"
												ng-model="BunkerRateData.miscellaneousQty | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on"></span>
										</div>
									</div>
									
									 <!-- Total Amount -->
						            <div class="form-group">
						                <label class="col-md-4 control-label">Total Amount</label>
						             
						            </div>
									
									<div class="form-group">
						                <label class="col-md-4 control-label">Discount (%)</label>
						               
						            </div>
						
						            <!-- Discount Amount -->
						            <div class="form-group">
						                <label class="col-md-4 control-label">DiscountAmount</label>
						          
						            </div>
						
						            <!-- Tax Amount -->
						          <!--   <div class="form-group">
						                <label class="col-md-4 control-label">Tax Amount</label>
						              
						            </div> -->
						
						            <!-- Grand Total Amount -->
						            <div class="form-group">
						                <label class="col-md-4 control-label">Grand Total Amount</label>
						             
						            </div>
						
						            <!-- Attachment -->
						            <div class="form-group">
						                <label class="col-md-4 control-label">Attachment</label>
						              
						            </div>
									
									
									
 

									<div class="form-group" ng-if="fobarging_id">
										<label class="col-md-4 control-label"> FO BARGING</label>
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="fobarging" id="fobarging" placeholder="0.00"
												ng-model="BunkerRateData.fobarging | number:2"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on"></span>
										</div>
										<div class="col-md-3 inputGroupContainer">
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0" ng_model="BunkerRateData.fo_radio"
													value="PMT" name="FO"
													ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <i></i> PMT
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0 padding-right-10"
													ng_model="BunkerRateData.fo_radio" value="LUMSUM" name="FO" />
													<i></i> LUMSUM
												</label>
											</div>
											<!-- 								<input type="radio" name="FO" value="PMT" ng-model="BunkerRateData.fo_radio">PMT   -->
											<!-- 								<input type="radio" name="FO" value="LUMSUM" ng-model="BunkerRateData.fo_radio">LUMSUM -->
										</div>


									</div>

									<div class="form-group" ng-if="gobarging_id">
										<label class="col-md-4 control-label"> GO BARGING</label>
										<div class="col-md-4 inputGroupContainer">

											<input type="text" class="form-control text-right input-sm"
												name="gobarging" id="gobarging" placeholder="0.00"
												ng-model="BunkerRateData.gobarging | number:2"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on"></span>

										</div>
										<div class="col-md-3 inputGroupContainer">

											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0"
													ng_model="BunkerRateData.go_radio | number:2" value="PMT"
													name="GO" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <i></i>
													PMT
												</label>
											</div>
											<div class="radio radio-inline">
												<label class="i-checks"> <input type="radio"
													class="radiobox style-0 padding-right-10"
													ng_model="BunkerRateData.go_radio | number:2"
													value="LUMSUM" name="GO"
													ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <i></i> LUMSUM
												</label>
											</div>
										</div>

									</div>
								</div>
								<div class="col-sm-6 col-md-6 col-lg-6 ">
									<div class="form-group">
										<label class="col-md-4 col-md-offset-3 control-label">
											<b>Rate (USD)</b>
										</label>
									</div>


									<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="fueloil" placeholder="0.00" id="fueloil"
												ng-model="BunkerRateData.fueloil | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class=" add-on"></span>

										</div>
									</div>

									<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="gasoil" placeholder="0.00" id="gasoil"
												ng-model="BunkerRateData.gasoil | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on "></span>
										</div>
									</div>
<!-- 									<div class="form-group"> -->
<!-- 										<div class="col-md-8 inputGroupContainer"> -->
<!-- 											<input type="text" class="form-control text-right input-sm" -->
<!-- 												name="fuelOilHsRate" placeholder="0.00" id="fuelOilHsRate" -->
<!-- 												ng-model="BunkerRateData.fuelOilHsRate | number:2" -->
<!-- 												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span -->
<!-- 												class="add-on "></span> -->
<!-- 										</div> -->
<!-- 									</div> -->
								<!-- 	<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="fuelOilLsRate" placeholder="0.00" id="fuelOilLsRate"
												ng-model="BunkerRateData.fuelOilLsRate | number:2"
												ng-pattern-restrict="^\d+(?:\.\d{0,2})?$" /> <span
												class="add-on "></span>
										</div>
									</div> -->
									<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="fuelOilVls" placeholder="0.00" id="fuelOilVls"
												ng-model="BunkerRateData.fuelOilVls | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on "></span>
										</div>
									</div>
									<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="lsMgo" placeholder="0.00" id="lsMgo"
												ng-model="BunkerRateData.lsMgo | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on "></span>
										</div>
									</div>

									<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="fuelOilUls" placeholder="0.00" id="fuelOilUls"
												ng-model="BunkerRateData.fuelOilUls | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on "></span>
										</div>
									</div>
									
									<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="bargingFee" id="bargingFee" placeholder="0.00"
												ng-model="BunkerRateData.bargingFee | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on"></span>
										</div>
									</div>

									<div class="form-group">
										<div class="col-md-8 inputGroupContainer">
											<input type="text" class="form-control text-right input-sm"
												name="miscellaneous" id="miscellaneous" placeholder="0.00"
												ng-model="BunkerRateData.miscellaneous | number:4"
												ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" /> <span
												class="add-on"></span>
										</div>
									</div>
									
									 <!-- Total Amount -->
						            <div class="form-group">
						                <div class="col-md-8 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="totalamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.totalamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
									
									<div class="form-group">
						               
						                <div class="col-md-8 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.discount"
						                           ng-change="calculateTotal(BunkerRateData)"
						                           ng-pattern-restrict="^\d{0,2}(\.\d{0,2})?$" />
						                </div>
						            </div>
						
						            <!-- Discount Amount -->
						            <div class="form-group">
						                <div class="col-md-8 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discountamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.discountamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Tax Amount -->
						        <!--     <div class="form-group">
						                <div class="col-md-8 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="taxamount_{{$index}}" placeholder="0"
						                           ng-change="calculateTotal(BunkerRateData)"
						                           ng-model="BunkerRateData.taxamount"
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div> -->
						
						            <!-- Grand Total Amount -->
						            <div class="form-group">
						                <div class="col-md-8 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="grandtotalamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.grandtotalamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Attachment -->
						       <!--      <div class="form-group">
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="file" class="form-control input-sm"
						                           name="attachment_{{$index}}"
						                           ng-model="BunkerRateData.attachment1"
						                           accept=".pdf,.doc,.docx,.jpg,.png"/>
						                </div>
						            </div> -->
						            
						               <!-- Attachment -->
						         <!--    <div class="form-group">
						                <div class="col-md-3 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="uploadText" ng-model="BunkerRateData.attachment1"> 
									</div>
									<div class="col-md-1">
										<button class="btn btn-success" ng-click="AttachmentBunker($index)">upload</button>
									</div>
						                
						            </div> -->
						          <div class="col-sm-12 col-md-6 col-lg-6">
											<div class=""
												ng-repeat="(tIndex, filelist) in BunkerRateData.quotesfiles">
												<a id="tbeditExport{{tIndex}}" style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a>
												<div ng-if="filelist.quotation!=''">
													{{tIndex+1}} ) <a ng-click="downloadeditFile(tIndex)"
														style="color: green">{{filelist.filename}}</a>
												</div>

											</div>
										</div>
						            </div>


								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Remarks</label>
								<div class="col-md-4 inputGroupContainer">

									<textarea class="form-control input-sm" name="remarks"
										id="remarks" ng-model="BunkerRateData.remarks" rows="5"
										style="resize: none">
									</textarea>
								</div>
							</div>


						</fieldset>
					</div>
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button id="draftApproveBunk"
								data-ng-if="BunkerRateData.approveStatus == 'Not Approved'"
								class="btn btn-success"
								ng-click="draftapproveBunker(BunkerRateForm,BunkerRateData,BunkerRateDataValidateData)"
								type="button">
								<i class=""></i> Draft Approve
							</button>
							<button  id="approveBunk"
								data-ng-if="BunkerRateData.approveStatus == 'Draft Approved'"
								class="btn btn-success"
								ng-click="approveBunker(BunkerRateForm,BunkerRateData,BunkerRateDataValidateData)"
								type="button">
								<i class=""></i> Approve
							</button>
							<button class="btn btn-danger" ng-click="cancelb()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

