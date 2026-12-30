<style>
 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 


 { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
</style>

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
					<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-4 control-label"> Supplier Name </label>
								<div class="col-md-6 inputGroupContainer" >
<!-- 									<selectivity list="supplierList" validation="required" friendly-name="Supplier Name" name="Supplier Name" form-name="BunkerRateForm" -->
<!-- 										property="BunkerRateData.supplierName" id="supplierCode" ng-change="onChangeSupplierName(supplierName)" ng-model="BunkerRateData.supplierName"></selectivity> -->
									<select class="form-control input-sm" ng-model="BunkerRateData.supplierName" ng-options="sup.id as sup.text for sup in supplierList" id="supplierCode"></select>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Date</label>
								<div class="col-md-6 inputGroupContainer">

							
 									<div class="input-group input-append date" >
										<input type="text" class="form-control input-sm" name="date"
											id="bunkerDate" ng-model="BunkerRateData.qdate" /> <span
											class="input-group-addon add-on"><span
											class="glyphicon glyphicon-calendar"></span></span>
									</div>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Bunker Request No</label>
								<div class="col-md-6 inputGroupContainer">
									<select class="form-control input-sm" ng-model="BunkerRateData.bunkerRequestNo" ng-options="bunk.id as bunk.text for bunk in bunkerList" id="bunkerRequest"></select>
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
							</fieldset>
							</div>
							
							<div class="col-sm-12 col-md-12 col-lg-6 col-lg-offset-3">
							<fieldset class="b-a width_100">
<!-- 							<legend>Fuel Type</legend> -->
							<legend class="width_20 padding-left-10 b-a" style="margin-left:4%;font-weight:600">Fuel Type
							</legend>
							<div class="form-group">
<!-- 								<label class="col-md-4 control-label"><b>Fuel Type</b></label>  -->
								<label class="col-md-2 col-md-offset-4 control-label"> <b>Rate (USD)</b> </label>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil</label>
								<div class="col-md-6 inputGroupContainer">
									<input type="text" class="form-control input-sm" name="fueloil"
										id="fueloil" ng-model="BunkerRateData.fueloil" style="border-color:white"/> <span
										class=" add-on"></span>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Gas Oil</label>
								<div class="col-md-6 inputGroupContainer">


									<input type="text" class="form-control input-sm" name="gasoil"
										id="gasoil" ng-model="BunkerRateData.gasoil" style="border-color:white"/> <span
										class="add-on "></span>
								</div>
							</div>

						
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(LS)</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="fuelOilVls" id="fuelOilVls"
										ng-model="BunkerRateData.fuelOilVls" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
						
							<div class="form-group">
								<label class="col-md-4 control-label"> LS MGO</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="lsMgo" id="lsMgo"
										ng-model="BunkerRateData.lsMgo" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Fuel Oil(ULS)</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="fuelOilUls" id="fuelOilUls"
										ng-model="BunkerRateData.fuelOilUls" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							
							</div>
							
								<div class="form-group">
								<label class="col-md-4 control-label"> Miscellaneous</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="miscellaneous" id="miscellaneous"
										ng-model="BunkerRateData.miscellaneous" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
							
								<div class="form-group">
								<label class="col-md-4 control-label"> Barging Fee </label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="bargingFee" id="bargingFee"
										ng-model="BunkerRateData.bargingFee" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Total Amount</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="totalamount" id="totalamount"
										ng-model="BunkerRateData.totalamount" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label"> Discount (%)</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="discount" id="discount"
										ng-model="BunkerRateData.discount" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-4 control-label"> Discount Amount</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="discountamount" id="discountamount"
										ng-model="BunkerRateData.discountamount" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-4 control-label">Tax Amount</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="taxamount" id="taxamount"
										ng-model="BunkerRateData.taxamount" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div> -->
							<div class="form-group">
								<label class="col-md-4 control-label">Grand Total Amount</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="grandtotalamount" id="grandtotalamount"
										ng-model="BunkerRateData.grandtotalamount" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div>
							<!-- <div class="form-group">
								<label class="col-md-4 control-label"> Attachment</label>
								<div class="col-md-6 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="attachment1" id="attachment1"
										ng-model="BunkerRateData.attachment1" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
							</div> -->
							
							<div class="form-group">
    <label class="col-md-4 control-label" style="padding-top: 5px;"> File Upload </label>
    
    <div class="col-md-6">
        
        <!-- Quotation Files Loop -->
        <div ng-repeat="qf in BunkerRateData.quotesfiles" style="margin-bottom: 5px;">
            <span style="font-weight: 500;">{{$index + 1}})</span> 
            
            <a href="{{qf.filepath}}/{{qf.filename}}" 
               target="_blank" 
               rel="noopener noreferrer"
               style="color: #00a896; font-weight: bold; text-decoration: underline; pointer-events: auto !important; cursor: pointer !important;">
                {{qf.filename}}
            </a>
        </div>

        <div ng-repeat="f in BunkerRateData.files" style="margin-bottom: 5px;">
            <span style="font-weight: 500;">{{$index + 1}})</span> 
            
            <a href="{{f.filepath}}/{{f.filename}}" 
               target="_blank" 
               rel="noopener noreferrer"
               style="color: #00a896; font-weight: bold; text-decoration: underline; pointer-events: auto !important; cursor: pointer !important;">
                {{f.filename}}
            </a>
        </div>

        <div ng-if="BunkerRateData.attachment1 && BunkerRateData.quotesfiles.length == 0 && BunkerRateData.files.length == 0">
             <span style="font-weight: 500;">1)</span> 
             <a href="uploads/bunker/{{BunkerRateData.attachment1}}" 
               target="_blank" 
               rel="noopener noreferrer"
               style="color: #00a896; font-weight: bold; text-decoration: underline; pointer-events: auto !important; cursor: pointer !important;">
                {{BunkerRateData.attachment1}}
            </a>
        </div>

        <div ng-if="(!BunkerRateData.files || BunkerRateData.files.length == 0) && (!BunkerRateData.quotesfiles || BunkerRateData.quotesfiles.length == 0) && !BunkerRateData.attachment1">
            <span style="color: #999; font-style: italic;">No files found in DB</span>
        </div>

    </div>
</div>
							
							
							
						 	<div class="form-group"  ng-show="fobarging_id">
								<label class="col-md-4 control-label"> FO BARGING</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="fobarging" id="fobarging"
										ng-model="BunkerRateData.fobarging" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
								<div class="col-md-4 inputGroupContainer">
								<input type="text" class="form-control input-sm" name="FO" value="PMT" ng-if="BunkerRateData.fo_radio=='PMT'" style="border-color:white">
								<input type="text" class="form-control input-sm" name="FO" value="LUMSUM" ng-if="BunkerRateData.fo_radio=='LUMSUM'" style="border-color:white">
								</div>
								
								
							</div>
							
							<div class="form-group"  ng-show="gobarging_id">
								<label class="col-md-4 control-label"> GO BARGING</label>
								<div class="col-md-4 inputGroupContainer">

									<input type="text" class="form-control input-sm"
										name="gobarging" id="gobarging"
										ng-model="BunkerRateData.gobarging" style="border-color:white"/> <span
										class="add-on"></span>

								</div>
								<div class="col-md-4 inputGroupContainer">
								<input type="text" class="form-control input-sm" name="GO" value="PMT" ng-if="BunkerRateData.go_radio=='PMT'" style="border-color:white">
								<input type="text" class="form-control input-sm" name="GO" value="LUMSUM" ng-if="BunkerRateData.go_radio=='LUMSUM'" style="border-color:white">
								</div>
								
								
							</div>
 
							<div class="form-group">
								<label class="col-md-4 control-label"> Remarks</label>
								<div class="col-md-6 inputGroupContainer">

									<textarea class="form-control input-sm" name="remarks" id="remarks" ng-model="BunkerRateData.remarks" rows="5" style="resize:none;border-color:white">
									</textarea>


								</div>
							</div>
						</fieldset>
					</div>
				</div>


				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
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
