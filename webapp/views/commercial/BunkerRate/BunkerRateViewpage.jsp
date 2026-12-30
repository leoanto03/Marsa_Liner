<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="BunkerRateForm"
				novalidate>
<!-- 				<ng-submit="save(BunkerRateDataForm,BunkerRateData,BunkerRateDataValidateData)"> -->
				<input type="hidden" ng-model="BunkerRateData.vendorCode" >
				<input type="hidden" ng-model="BunkerRateData.vendorCurrCode" >
				<input type="hidden" ng-model="BunkerRateData.vendorExgRate" >
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<fieldset ng-disabled="viewDisable">
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Supplier Name <span style="color: red;">*</span></label>
									<div class="col-md-4 inputGroupContainer" >
										<selectivity list="supplierList" validation="required" friendly-name="Supplier Name" name="Supplier Name" form-name="BunkerRateForm"
											property="BunkerRateData.supplierName" id="supplierCode" ng-model="BunkerRateData.supplierName"></selectivity>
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
										<div class='input-group date datetimepick'>
								         <input type="text" class="form-control input-sm" name="date" ng-model="BunkerRateData.qdate" placeholder="dd/mm/yyyy"
								          value="{{BunkerRateData.qdate}}" id="bunkerDate"/> <span class="input-group-addon"> <span
								          class="glyphicon glyphicon-calendar"> </span>
								         </span>
								        </div>	
	
									</div>
								</div>
							</div>
							<div class="col-sm-6 col-md-6 col-lg-6">
								<div class="form-group">
									<label class="col-md-4 control-label"> Bunker Request No</label> 
									<div class="col-md-4 inputGroupContainer">
										<!-- <selectivity list="bunkerList" validation="required" friendly-name="Bunker Request No" name="Bunker Request No" form-name="BunkerRateForm"
											property="BunkerRateData.bunkerRequestNo" ng-model="BunkerRateData.bunkerRequestNo" id="bunkerRequest" ></selectivity> -->
									<input type="text" class="form-control input-sm" ng-model="BunkerRateData.bunkerRequestNo">
									</div>
									
								</div>
								
								<!-- <div class="form-group">
								<label class="col-md-4 control-label"> Bunker Request No</label>
								<div class="col-md-6 inputGroupContainer">
									<select class="form-control input-sm" ng-model="BunkerRateData.bunkerRequestNo" ng-options="bunk.id as bunk.text for bunk in bunkerList" id="bunkerRequest"></select>
								</div>
							</div>		 -->	
								<div class="form-group">
									<label class="col-md-4 control-label"> Voyage</label>
									<div class="col-md-4 inputGroupContainer" >
										<input type="text" class="form-control input-sm" ng-model="BunkerRateData.voyage" ng-disabled="true" />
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
							</div>
							
						</fieldset>
					</div>
						
						<div class="col-sm-12 col-md-8 col-lg-8 col-lg-offset-2">
							<fieldset class="b-a width_100" ng-disabled="viewDisable">
							<legend class="width_20 padding-left-10 b-a" style="margin-left:5%;font-weight:600">Fuel Type
							</legend>
								<div class="form-group">
									<label class="col-md-4 col-md-offset-3 control-label"> <b>Rate (USD)</b> </label>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(HS)</label>
								<div class="col-md-4 inputGroupContainer">
									<input type="text" class="form-control text-right input-sm" name="fueloil" placeholder="0.00"
										id="fueloil" ng-model="BunkerRateData.fueloil" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class=" add-on"></span>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Gas Oil</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm" name="gasoil" placeholder="0.00"
										id="gasoil" ng-model="BunkerRateData.gasoil" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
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
<!-- 							</div> -->
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(VLS)</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm" name="fuelOilVls" placeholder="0.00"
										id="gasoil" ng-model="BunkerRateData.fuelOilVls" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> LS MGO</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm" name="lsMgo" placeholder="0.00"
										id="gasoil" ng-model="BunkerRateData.lsMgo" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(ULS)</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm" name="fuelOilUls" placeholder="0.00"
										id="gasoil" ng-model="BunkerRateData.fuelOilUls" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Barging Fee</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm" name="bargingFee" placeholder="0.00"
										id="bargingFee" ng-model="BunkerRateData.bargingFee" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on "></span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Miscellaneous</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm"
										name="miscellaneous" id="miscellaneous" placeholder="0.00"
										ng-model="BunkerRateData.miscellaneous" ng-pattern-restrict="^\d+(?:\.\d{0,4})?$"/> <span
										class="add-on"></span>
								</div>
							</div>
							
							<div class="form-group">
						                <label class="col-md-4 control-label">Discount (%)</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.discount"
						                           ng-change="calculateTotal(BunkerRateData)"
						                           ng-pattern-restrict="^\d{0,2}(\.\d{0,2})?$" />
						                </div>
						            </div>
						
						            <!-- Discount Amount -->
						            <div class="form-group">
						                <label class="col-md-4 control-label">Discount Amount</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="discountamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.discountamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Tax Amount -->
						          <!--   <div class="form-group">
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
						                <label class="col-md-4 control-label">Total Amount</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="text" class="form-control text-right input-sm"
						                           name="totalamount_{{$index}}" placeholder="0"
						                           ng-model="BunkerRateData.totalamount" readonly
						                           ng-pattern-restrict="^\d+(?:\.\d{0,4})?$" />
						                </div>
						            </div>
						
						            <!-- Attachment -->
						       <!--      <div class="form-group">
						                <label class="col-md-4 control-label">Attachment</label>
						                <div class="col-md-4 inputGroupContainer">
						                    <input type="file" class="form-control input-sm"
						                           name="attachment_{{$index}}"
						                           ng-model="BunkerRateData.attachment1"
						                           accept=".pdf,.doc,.docx,.jpg,.png"/>
						                </div>
						            </div> -->
						            
						              <!-- Attachment -->
						           		<div class="form-group">
												<label class="col-md-4 control-label">Attachment </label>
										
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
							
							
						 	<div class="form-group"  ng-if="fobarging_id">
								<label class="col-md-4 control-label"> FO BARGING</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm"
										name="fobarging" id="fobarging" placeholder="0.00"
										ng-model="BunkerRateData.fobarging" ng-pattern-restrict="^\d+(?:\.\d{0,2})?$"/> <span
										class="add-on"></span>
								</div>
								<div class="col-md-3 inputGroupContainer">
									<div class="radio radio-inline">
							         	 <label class="i-checks">
							           	 <input type="radio" class="radiobox style-0" ng_model="BunkerRateData.fo_radio" value="PMT"
							           	  name="FO" />
							             <i></i>
							             PMT
							          </label>
        									</div>
        									<div class="radio radio-inline">
							         	 <label class="i-checks">
							           	 <input type="radio" class="radiobox style-0 padding-right-10" ng_model="BunkerRateData.fo_radio" value="LUMSUM"
							           	  name="FO" />
							             <i></i>
							             	LUMSUM
							          </label>
        									</div>
<!-- 								<input type="radio" name="FO" value="PMT" ng-model="BunkerRateData.fo_radio">PMT   -->
<!-- 								<input type="radio" name="FO" value="LUMSUM" ng-model="BunkerRateData.fo_radio">LUMSUM -->
								</div>
								
								
							</div>
							
							<div class="form-group"  ng-if="gobarging_id">
								<label class="col-md-4 control-label"> GO BARGING</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control text-right input-sm"
										name="gobarging" id="gobarging" placeholder="0.00"
										ng-model="BunkerRateData.gobarging" /> <span
										class="add-on"></span>

								</div>
								<div class="col-md-3 inputGroupContainer">
								
								<div class="radio radio-inline">
							         	 <label class="i-checks">
							           	 <input type="radio" class="radiobox style-0" ng_model="BunkerRateData.go_radio" value="PMT"
							           	  name="GO" />
							             <i></i>
							             PMT
							          </label>
        									</div>
        									<div class="radio radio-inline">
							         	 <label class="i-checks">
							           	 <input type="radio" class="radiobox style-0 padding-right-10" ng_model="BunkerRateData.go_radio" value="LUMSUM"
							           	  name="GO" />
							             <i></i>
							             	LUMSUM
							          </label>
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
				</div>


				<div class="form-actions">
					<!-- <div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!isEdit" id="save_bunker" ng-click="save(BunkerRateForm,BunkerRateData,BunkerRateDataValidateData)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-if="isEdit" ng-click="update(BunkerRateForm,BunkerRateData,BunkerRateDataValidateData)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info"
								ng-click="barging(BunkerRateData)">
								<i class="fa"></i> Add Barging
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button> -->
							<button class="btn btn-danger" ng-click="cancelConfirm()" type="button">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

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
