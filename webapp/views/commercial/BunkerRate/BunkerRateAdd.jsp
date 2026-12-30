<!DOCTYPE html>
<html>
<head>
<meta name="viewport" content="width=device-width, initial-scale=1">
<style>
.switch {
  position: relative;
  display: inline-block;
  width: 60px;
  height: 34px;
}

.switch input { 
  opacity: 0;
  width: 0;
  height: 0;
}

.slider {
  position: absolute;
  cursor: pointer;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: #ccc;
  -webkit-transition: .4s;
  transition: .4s;
}

.slider:before {
  position: absolute;
  content: "";
  height: 26px;
  width: 26px;
  left: 4px;
  bottom: 4px;
  background-color: white;
  -webkit-transition: .4s;
  transition: .4s;
}

input:checked + .slider {
  background-color: #2196F3;
}

input:focus + .slider {
  box-shadow: 0 0 1px #2196F3;
}

input:checked + .slider:before {
  -webkit-transform: translateX(26px);
  -ms-transform: translateX(26px);
  transform: translateX(26px);
}

/* Rounded sliders */
.slider.round {
  border-radius: 34px;
}

.slider.round:before {
  border-radius: 50%;
}

</style>
</head>

<body>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="BunkerRateForm"
				novalidate>
<!-- 				<ng-submit="save(BunkerRateDataForm,BunkerRateData,BunkerRateDataValidateData)"> -->
				
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<!-- <div class="form-group" ng-if="!BunkerRateData.selectedQuoteCount">
									<label class="col-md-4 control-label"> Supplier Name <span style="color: red;">*</span></label>
									<div class="col-md-4 inputGroupContainer" >
										<selectivity list="supplierList" validation="required" friendly-name="Supplier Name" name="Supplier Name" form-name="BunkerRateForm"
											property="BunkerRateData.supplierName" id="supplierCode" ng-model="BunkerRateData.supplierName"></selectivity>
									</div>
								</div> -->
								
									<div class="form-group"ng-if="!isEdit">
								    <label class="col-md-4 control-label">Select Quote</label>
								    <div class="col-md-4 inputGroupContainer">
								        <select class="form-control" ng-model="BunkerRateData.selectedQuoteCount" ng-change="onQuoteChange()">
								            <option value="">-- Select --</option>
								            <option ng-repeat="num in [].constructor(10) track by $index" value="{{$index + 1}}">
								                {{$index + 1}}
								            </option>
								        </select>
								    </div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel Name</label>
									<div class="col-md-4 inputGroupContainer" >
										<input type="hidden" class="form-control input-sm" ng-model="BunkerRateData.vesselCode" ng-disabled="true" />
										<input type="text" class="form-control input-sm" ng-model="BunkerRateData.vesselName" ng-disabled="true" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Nomination Date</label>
									<div class="col-md-4 inputGroupContainer">
										<ng-bs3-datepicker data-ng-model="BunkerRateData.qdate"
										date-format="DD/MM/YYYY " form-name="BunkerRateForm"
										name="bunkerDate" id="bunkerDate" validation="required"
										friendly-name="Nomination Date" />
										
<!-- 										<div class='input-group date datetimepick'> -->
<!-- 								         <input type="text" class="form-control input-sm" name="date" ng-model="BunkerRateData.qdate" placeholder="dd/mm/yyyy" -->
<!-- 								          value="{{BunkerRateData.qdate}}" id="bunkerDate"/> <span class="input-group-addon"> <span -->
<!-- 								          class="glyphicon glyphicon-calendar"> </span> -->
<!-- 								         </span> -->
<!-- 								        </div>	 -->
	
									</div>
								</div>
								
							<!-- 	<div class="form-group"ng-if="!isEdit">
								    <label class="col-md-4 control-label">Select Quote</label>
								    <div class="col-md-4 inputGroupContainer">
								        <select class="form-control" ng-model="BunkerRateData.selectedQuoteCount" ng-change="onQuoteChange()">
								            <option value="">-- Select --</option>
								            <option ng-repeat="num in [].constructor(10) track by $index" value="{{$index + 1}}">
								                {{$index + 1}}
								            </option>
								        </select>
								    </div>
								</div> -->
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Bunker Request No <span style="color: red;">*</span></label>
									<div class="col-md-4 inputGroupContainer">
										<selectivity list="bunkerList" validation="required" friendly-name="Bunker Request No" name="Bunker Request No" form-name="BunkerRateForm"
											property="BunkerRateData.bunkerRequestNo" ng-model="BunkerRateData.bunkerRequestNo" id="bunkerRequest" ng-if="!isDraftorApprove"></selectivity>
											
										
									</div>
								</div>			
								<div class="form-group">
									<label class="col-md-4 control-label"> Voyage</label>
									<div class="col-md-4 inputGroupContainer" >
										<input type="text" class="form-control input-sm" ng-model="BunkerRateData.voyage" ng-disabled="true" />
									</div>
								</div>					
							 <!-- 	<div class="form-group">
									<label class="col-md-4 control-label"> Attachment </label>
									<div class="col-md-4 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="uploadText" ng-model="BunkerRateData.attachment"> 
									</div>
									<div class="col-md-2">
										<button class="btn btn-success" ng-click="fileUploadBunker()">upload</button>
									</div>
								</div>  -->
											<div class="form-group">
												<label class="col-md-4 control-label">File Upload </label>
												<div class="col-md-6">
													<div class="input-group">
														<input id="fileUpload" type="file"
															class="form-control btn-primary" name="excelfile"
															onchange="angular.element(this).scope().uploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadfiles()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											</div>
										
										<div class="col-sm-12 col-md-6 col-lg-6">
											<div class=""
												ng-repeat="(tIndex, filelist) in BunkerRateData.files">
												<a id="tbnewExport{{tIndex}}" style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a>
												<div ng-if="filelist.quotation!=''">
													{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
														style="color: green">{{filelist.filename}}</a>
												</div>

												<div ng-if="filelist.quotation==''">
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
							
						</fieldset>
					</div>
						
						<div class="row">
						    <!-- Use ng-repeat to generate quote sections dynamically -->
						    <!-- Each quote will take 4 columns on medium and large screens, allowing 3 per row -->
						    <div class="col-xs-12 col-sm-6 col-md-4" ng-repeat="quote in BunkerRateData.quotes track by $index"ng-if="!isEdit">
						        <fieldset class="b-a width_100">
						            <legend class="width_20 padding-left-10 b-a" style="margin-left:5%;font-weight:600">
						                Fuel Type {{$index + 1}}
						            </legend>
						            <div class="form-group">
						                <!-- Removed col-md-offset-3 here, adjust if needed for alignment within the smaller column -->
						                <label class="col-md-12 control-label text-center"> <b>Rate (USD)</b> </label>
						            </div>
						            	<div class="form-group">
									<label class="col-md-4 control-label"> Supplier Name</label>
									<div class="col-md-6 inputGroupContainer" >
										<selectivity list="supplierList" friendly-name="Supplier Name"
											property="quote.supplierName"  ng-model="quote.supplierName" id="supplierCode{{$index}}" ng-init="initSelectivity(quote,$index)"></selectivity>
									</div>
								</div>
						
						            <!-- Fuel Oil(HS) -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> Fuel Oil(HS)</label>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="fueloilReq_{{$index}}" placeholder="0.00"
						                        ng-model="quote.fueloilReq" disabled/>
						                </div>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="fueloil_{{$index}}" placeholder="0.00"
						                        ng-model="quote.fueloil"
						                        ng-change="calculateTotal(quote)"
						                         ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>
						                </div>
						            </div>
						
						            <!-- Gas Oil -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> Gas Oil</label>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="gasoilReq_{{$index}}" placeholder="0.00"
						                        ng-model="quote.gasoilReq" disabled/>
						                </div>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="gasoil_{{$index}}" placeholder="0.00"
						                    ng-change="calculateTotal(quote)"
						                        ng-model="quote.gasoil" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>
						                </div>
						            </div>
						
						            <!-- Fuel Oil(VLS) -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> Fuel Oil(VLS)</label>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="fuelOilVlsReq_{{$index}}" placeholder="0.00"
						                        ng-model="quote.fuelOilVlsReq" disabled/>
						                </div>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="fuelOilVls_{{$index}}" placeholder="0.00"
						                    ng-change="calculateTotal(quote)"
						                        ng-model="quote.fuelOilVls" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>
						                </div>
						            </div>
						
						            <!-- LS MGO -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> LS MGO</label>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="lsMgoReq_{{$index}}" placeholder="0.00"
						                        ng-model="quote.lsMgoReq" disabled/>
						                </div>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="lsMgo_{{$index}}" placeholder="0.00"
						                    ng-change="calculateTotal(quote)"
						                        ng-model="quote.lsMgo" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>
						                </div>
						            </div>
						
						            <!-- Fuel Oil(ULS) -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> Fuel Oil(ULS)</label>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="fuelOilUlsReq_{{$index}}" placeholder="0.00"
						                        ng-model="quote.fuelOilUlsReq" disabled/>
						                </div>
						                <div class="col-md-3 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm" name="fuelOilUls_{{$index}}" placeholder="0.00"
						                    ng-change="calculateTotal(quote)"
						                        ng-model="quote.fuelOilUls" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>
						                </div>
						            </div>
						
						            <!-- Miscellaneous -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> Miscellaneous</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                        name="miscellaneous_{{$index}}" placeholder="0.00"
						                        ng-change="calculateTotal(quote)"
						                        ng-model="quote.miscellaneous" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>
						                </div>
						            </div>
						
						            <!-- Barging Fee -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> Barging Fee</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                        name="bargingFee_{{$index}}" placeholder="0.00"
						                        ng-change="calculateTotal(quote)"
						                        ng-model="quote.bargingFee" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/>
						                </div>
						            </div>
						            
						               <!-- Total Amount -->
						            <div class="form-group">
						                <label class="col-md-6 control-label">Total Amount</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="totalamount_{{$index}}" placeholder="0"
						                           ng-model="quote.totalamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Discount (%) -->
						             <div class="form-group">
						                <label class="col-md-6 control-label">Discount (%)</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discount_{{$index}}" placeholder="0"
						                           ng-model="quote.discount"
						                           ng-change="calculateTotal(quote, 'PERCENT')"
						                           ng-pattern-restrict="^\d{0,2}(\.\d{0,2})?$" />
						                </div>
						            </div>
						
						            <!-- Discount Amount -->
						            <div class="form-group">
						                <label class="col-md-6 control-label">Discount Amount</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discountamount_{{$index}}" placeholder="0"
						                           ng-model="quote.discountamount" 
						                            ng-change="calculateTotal(quote, 'AMOUNT')"
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Tax Amount -->
						            <!-- <div class="form-group">
						                <label class="col-md-6 control-label">Tax Amount</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="taxamount_{{$index}}" placeholder="0"
						                           ng-change="calculateTotal(quote)"
						                           ng-model="quote.taxamount"
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div> -->
						
						            <!-- Grand Total Amount -->
						            <div class="form-group">
						                <label class="col-md-6 control-label">Grand Total Amount</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="grandtotalamount_{{$index}}" placeholder="0"
						                           ng-model="quote.grandtotalamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Attachment -->
						            <!-- <div class="form-group">
						                <label class="col-md-6 control-label">Attachment</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <input type="file" class="form-control input-sm"
						                           name="attachment_{{$index}}"
						                           ng-model="quote.attachment1"
						                           accept=".pdf,.doc,.docx,.jpg,.png"/>
						                </div>
						                
						                <div class="col-md-3 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="uploadText" ng-model="quote.attachment1"> 
									</div>
									<div class="col-md-1">
										<button class="btn btn-success" ng-click="AttachmentBunker($index)">upload</button>
									</div>
						                
						            </div> -->
						            
						            <div class="form-group">
												<label class="col-md-6 control-label">File Upload </label>
												<div class="col-md-6">
													<div class="input-group">
														<input type="file"
       id="fileUpload_{{$index}}"
       class="form-control btn-primary"
       onchange="angular.element(this).scope().uploadDtlFile(this, this.getAttribute('data-index'))"
       data-index="{{$index}}">


														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="adduploadDtlfiles($index)" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											
										
										<div class="col-sm-12 col-md-6 col-lg-6">
											<div class=""
												ng-repeat="(tIndex, filelist) in quote.files">
												<a id="tbnewExport{{tIndex}}" style="display: none"
													href="{{filelist.filepath}}/{{filelist.filename}}"
													download="{{filelist.filename}}"></a>
												<div ng-if="filelist.quotation!=''">
													{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
														style="color: green">{{filelist.filename}}</a>
												</div>

												<div ng-if="filelist.quotation==''">
													{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
													<button class="btn btn-default input-sm" type="button"
														ng-click="deleteuploadfiles(qIndex, fIndex)"
														data-toggle="tooltip" title="Delete file">
														<i class="fa fa-trash"></i>
													</button>
												</div>

											</div>
										</div>
										
										</div>
						
						            <!-- Remarks -->
						            <div class="form-group">
						                <label class="col-md-6 control-label"> Remarks</label>
						                <div class="col-md-6 inputGroupContainer">
						                    <textarea class="form-control input-sm" name="remarks_{{$index}}" ng-model="quote.remarks" rows="5" style="resize:none"></textarea>
						                </div>
						            </div>
						
						            <!-- Hidden fields for vendor data -->
						            <input type="hidden" ng-model="quote.vendorCode" >
						            <input type="hidden" ng-model="quote.vendorCurrCode" >
						            <input type="hidden" ng-model="quote.vendorExgRate" >
						
						        </fieldset>
						    </div>
						</div>
				</div>
				
				<div class="col-sm-12 col-md-8 col-lg-8 col-lg-offset-2" ng-if="isEdit">
							<fieldset class="b-a width_100">
							<legend class="width_20 padding-left-10 b-a" style="margin-left:5%;font-weight:600">Fuel Type
							</legend>
								<div class="form-group">
									<label class="col-md-4 col-md-offset-3 control-label"> <b>Rate (USD)</b> </label>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(HS)</label>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="fueloilReq" ng-change="calculateTotal(BunkerRateData)" placeholder="0.00"
										id="fueloilReq" ng-model="BunkerRateData.fueloilReq" disabled/> <span
										class=" add-on"></span>

								</div>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="fueloil" placeholder="0.00"
										id="fueloil" ng-change="calculateTotal(BunkerRateData)" ng-model="BunkerRateData.fueloil" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class=" add-on"></span>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Gas Oil</label>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="gasoilReq" placeholder="0.00"
										id="gasoilReq" ng-model="BunkerRateData.gasoilReq" disabled/> <span
										class="add-on "></span>
								</div>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="gasoil" placeholder="0.00"
										id="gasoil"ng-change="calculateTotal(BunkerRateData)" ng-model="BunkerRateData.gasoil" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>

							<!-- <div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(LS)</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm" name="fuelOilLs" placeholder="0.00"
										id="fuelOilLs" ng-model="BunkerRateData.fuelOilLs" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"/> <span
										class="add-on "></span>
								</div>
							</div> -->
<!-- 								<div class="form-group"> -->
<!-- 								<label class="col-md-4 control-label"> Fuel Oil(HS)</label> -->
<!-- 								<div class="col-md-4 inputGroupContainer"> -->

<!-- 									<input type="text" class="form-control text-right input-sm" name="fuelOilHs" placeholder="0.00" -->
<!-- 										id="fuelOilHs" ng-model="BunkerRateData.fuelOilHs" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"/> <span -->
<!-- 										class="add-on "></span> -->
<!-- 								</div> -->
<!-- 							
							</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(VLS)</label>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="fuelOilVlsReq" placeholder="0.00"
										id="fuelOilVlsReq" ng-model="BunkerRateData.fuelOilVlsReq" disabled/> <span
										class="add-on "></span>
								</div>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="fuelOilVls" placeholder="0.00"
										id="fuelOilVls" ng-model="BunkerRateData.fuelOilVls"ng-change="calculateTotal(BunkerRateData)" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> LS MGO</label>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="lsMgoReq" placeholder="0.00"
										id="lsMgoReq" ng-model="BunkerRateData.lsMgoReq" disabled/> <span
										class="add-on "></span>
								</div>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="lsMgo" placeholder="0.00"
										id="lsMgo" ng-model="BunkerRateData.lsMgo"ng-change="calculateTotal(BunkerRateData)" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(ULS)</label>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="fuelOilUlsReq" placeholder="0.00"
										id="fuelOilVlsReq" ng-model="BunkerRateData.fuelOilUlsReq" disabled/> <span
										class="add-on "></span>
								</div>
								<div class="col-md-2 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="fuelOilUls" placeholder="0.00"
										id="fuelOilVls" ng-model="BunkerRateData.fuelOilUls" ng-change="calculateTotal(BunkerRateData)"ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Miscellaneous</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm"
										name="miscellaneous" id="miscellaneous" placeholder="0.00"
										ng-model="BunkerRateData.miscellaneous" ng-change="calculateTotal(BunkerRateData)" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on"></span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Barging Fee</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm"
										name="bargingFee" id="bargingFee" placeholder="0.00"
										ng-model="BunkerRateData.bargingFee" ng-change="calculateTotal(BunkerRateData)"ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on"></span>
								</div>
							</div>
							
							    <div class="form-group">
						                <label class="col-md-4 control-label">Total Amount</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="totalamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.totalamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
							
						 	 <div class="form-group">
						                <label class="col-md-4 control-label">Discount (%)</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.discount"
						                           ng-change="calculateTotal(BunkerRateData, 'PERCENT')"
						                           ng-pattern-restrict="^\d{0,2}(\.\d{0,2})?$" />
						                </div>
						            </div>
						
						            <!-- Discount Amount -->
						            <div class="form-group">
						                <label class="col-md-4 control-label">Discount Amount</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discountamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.discountamount" 
						                           ng-change="calculateTotal(BunkerRateData, 'AMOUNT')"
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Tax Amount -->
						       <!--      <div class="form-group">
						                <label class="col-md-4 control-label">Tax Amount</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="taxamount_{{$index}}" placeholder="0"
						                           ng-change="calculateTotal(BunkerRateData)"
						                           ng-model="BunkerRateData.taxamount"
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div> -->
						
						            <!-- Total Amount -->
						            <div class="form-group">
						                <label class="col-md-4 control-label">Grand Total Amount</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="grandtotalamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.grandtotalamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            
						              <!-- Attachment -->
						  <!--           <div class="form-group">
						                <label class="col-md-4 control-label">Attachment</label>
						                <div class="col-md-3 inputGroupContainer">
										<input type="text" class="form-control input-sm" id="uploadText" ng-model="BunkerRateData.attachment1"> 
									</div>
									<div class="col-md-1">
										<button class="btn btn-success" ng-click="AttachmentBunker($index)">upload</button>
									</div>
						                
						            </div> -->
						            
						            
						            <div class="form-group">
												<label class="col-md-4 control-label">Attachment </label>
												<div class="col-md-6">
													<div class="input-group">
														<input id="fileUpload" type="file"
															class="form-control btn-primary" name="excelfile"
															onchange="angular.element(this).scope().edituploadFile(this)" />

														<span class="input-group-btn ">
															<button class="btn btn-info input-sm" type="button"
																ng-click="edituploadfiles()" data-toggle="tooltip"
																title="Add File">
																<i class="fa fa-plus"></i>
															</button>
														</span>
													</div>
												</div>
											
										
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

												<div ng-if="filelist.quotation==''">
													{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
													<button class="btn btn-default input-sm" type="button"
														ng-click="deleteuploadfilesinedit(filelist.filename)"
														data-toggle="tooltip" title="Delete file">
														<i class="fa fa-trash"></i>
													</button>
												</div>

											</div>
										</div>
						            </div>
 
							<div class="form-group">
								<label class="col-md-4 control-label"> Remarks</label>
								<div class="col-md-4 inputGroupContainer">

									<textarea class="form-control input-sm" name="remarks" id="remarks" ng-model="BunkerRateData.remarks" rows="5" style="resize:none">
									</textarea>


								</div>
							</div>
							</fieldset>
					</div>
				
				
				           	


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!isEdit" id="save_bunker" ng-click="save(BunkerRateForm,BunkerRateData,BunkerRateDataValidateData)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-if="isEdit" ng-click="update(BunkerRateForm,BunkerRateData,BunkerRateDataValidateData)">
								<i class="fa fa-save"></i> Update
							</button>
							<!-- <button class="btn btn-info"
								ng-click="barging(BunkerRateData)">
								<i class="fa"></i> Add Barging
							</button> -->
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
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

</body>
</html> 
<script type="text/ng-template" id="fileModal">
	<div class="modal-header"> File Upload</div>
		<div class="row">
			<div class="col-lg-12">
				<div class="col-lg-12">
					<input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadBunkerRateFile(this)"/>
				</div>
			</div> 
		</div>
		<div class="modal-footer">
			<button class="btn btn-info" type="button" ng-click="uploadBunkerRate()">OK</button>
			<button class="btn btn-danger" ng-click="closeBunkerRateDialog()">Cancel</button>
		</div>
 </script>
 
 <script type="text/ng-template" id="attachfile">
	<div class="modal-header"> File Upload</div>
		<div class="row">
			<div class="col-lg-12">
				<div class="col-lg-12">
					<input type="file" class="form-control btn-primary" name="excelfile" onchange="angular.element(this).scope().uploadAttachmentFile(this)"/>
				</div>
			</div> 
		</div>
		<div class="modal-footer">
			<button class="btn btn-info" type="button" ng-click="uploadAttachment()">OK</button>
			<button class="btn btn-danger" ng-click="closeBunkerRateDialog()">Cancel</button>
		</div>
 </script>
