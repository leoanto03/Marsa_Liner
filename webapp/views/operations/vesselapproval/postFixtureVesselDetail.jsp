<div class="panel-body">
	<form novalidate name="vesselDetailForm" method="POST"
		class="form-horizontal">
		<div class="row book-widget-row">
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-6 control-label"> Vessel Name </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.vesselName" name="vessel Name"
								friendly-name="Vessel Name" validation="required"
								ng-readonly="statusA||statusP" />
						</div>
					</div>
				</fieldset>
			</div>
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-6 control-label"> Vessel Code </label> <label
							class="col-md-1 control-label" ng-if="vesselMasterBean.isEdit">{{vesselMasterBean.vesselCode}}</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.vesselCode" name="Vessel Code"
								friendly-name="Vessel Code" validation="required|max_len:5"
								ng-readonly="statusA||statusP" maxlength="5" />
						</div>
					</div>
				</fieldset>
			</div>

		</div>
		<div class="row book-widget-row">
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<div class="col-md-12 text-center">
							<h4>COMMERCIAL</h4>
						</div>
					</div>
				</fieldset>
			</div>
			<!--  <div class="col-sm-12 col-md-4 col-lg-4">
    <fieldset>
     <div class="form-group">
      <div class="col-md-12 text-center">
       <h4>FEEDER</h4>
      </div>
     </div>
    </fieldset>
   </div> -->
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset></fieldset>
			</div>
		</div>
		<div class="row book-widget-row">
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<!-- <div class="form-group">
      <label class="col-md-6 control-label">
       Third Party
      </label>
      <div class="col-md-6">
       <div class="checkbox">
        <label class="i-checks">
         <input type="checkbox" class="checkbox style-0" name="isThirdParty" ng-model="vesselMasterBean.thirdParty" >
         <i></i>
        </label>
       </div>
      </div>
     </div> -->
					<div class="form-group">
						<label class="col-md-6 control-label"> Owner </label>
						<div class="col-md-6 inputGroupContainer">
							<selectivity list="ownerList" ng-model="vesselMasterBean.owner"
								property="vesselMasterBean.owner" id="Owner" name="Owner"
								validation="required" friendly-name="Owner" object="Owner"></selectivity>

							<!--  <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.owner" name="Owner" friendly-name="Owner"
        validation="required"  ng-readonly="statusA||statusP" /> -->

							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.ownerShortName" name="Owner"
								friendly-name="Owner" validation="required" ng-readonly="true" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Type Of Operation </label>
						<div class="col-md-6">
							<selectivity list="typeFlag" ng-model="vesselMasterBean.isFlag"
								property="vesselMasterBean.isFlag" id="isFlag" name="isFlag"
								validation="required" friendly-name="Type Of Operation"
								object="isFlag"></selectivity>
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> DWT </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.dwt" name="DWT" friendly-name="DWT"
								validation="required" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> GRT </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.grtNrt" name="grtNrt"
								friendly-name="GRT/NRT" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> NRT </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.netRegdTonnage" name="netRegdTonnage"
								friendly-name="NRT" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> LOA / LBP (M) </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.loaLbpM" name="loaLBP"
								friendly-name="LOA / LBP (M)" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Breadth </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.breadth" name="breadth"
								friendly-name="Breadth" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Summer DWT / Draft
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.summerDwtDraft" name="summerDwtDraft"
								friendly-name="Summer DWT / Draft" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Registry </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.registry" name="registry"
								friendly-name="Registry" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Class </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.cls" name="class"
								friendly-name="Class" validation="required" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> IMO Number </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.imoNumber" name="imoNumber"
								friendly-name="IMO Number" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Built </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.built" name="built"
								friendly-name="Built" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Nominal Teus </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.nominalTeus" name="Nominal Teus"
								friendly-name="Nominal Teus" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Effective Teus @ 14
							tons </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.effectiveTeus" name="effectiveTeus"
								friendly-name="Effective Teus" validation="required">
						</div>
					</div>

					<div class="form-group">
						<label class="col-md-6 control-label"> Geared/Non Geared </label>
						<div class="col-md-6">
							<div class="radio radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="gear"
									friendly-name="Geared/Non Geared"
									ng_model="vesselMasterBean.gearedString" value="Y"
									validation="required"> <i></i> Yes
								</label>
							</div>
							<div class="radio  radio-inline">
								<label class="i-checks"> <input type="radio"
									class="radiobox style-0" name="gear"
									friendly-name="Geared/Non Geared"
									ng_model="vesselMasterBean.gearedString" value="N"
									validation="required"> <i></i> No
								</label>
							</div>
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Reefer Capacity </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.reeferCapacity" name="reeferCapacity"
								friendly-name="Reefer Capacity" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> SATC NO </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								ng-model="vesselMasterBean.satcNo" name="satcNo"
								friendly-name="SATC No" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Call Sign </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm" name="callSign"
								friendly-name="Call Sign" ng-model="vesselMasterBean.callSign"
								validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Crane Capacity </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="craneCapacity" friendly-name="Crane Capacity"
								ng-model="vesselMasterBean.craneCapacity" placeholder="0"
								validation="required">
						</div>
					</div>


				</fieldset>
			</div>
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>

					<div class="form-group">
						<label class="col-md-6 control-label"> Flag / Official
							Number </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="flagOfficialNumber" friendly-name="Flag / Official Number"
								ng-model="vesselMasterBean.flagOfficialNumber"
								validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Fresh Water
							Capacity </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="freshWaterCapacity" friendly-name="Fresh Water Capacity"
								ng-model="vesselMasterBean.freshWaterCapacity"
								placeholder="0.00" validation="required">
						</div>
					</div>

					<div class="form-group" >
						<label class="col-md-6 control-label">FO ME Cons @ 8 kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.fomeCons8Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO ME Cons @ 9 kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.fomeCons9Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO ME Cons @ 10 kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.fomeCons10Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO ME Cons @ 11 kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.fomeCons11Kts" />
						</div>
					</div>

					<div class="form-group">
						<label class="col-md-6 control-label"> FO ME Cons @ 12 kts
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="FOMECons12kts" ng-model="vesselMasterBean.fomeCons12Kts"
								friendly-name="FO ME Cons @ 12 kts" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> FO ME Cons @ 13 kts
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="FOMECons13kts" friendly-name="FO ME Cons @ 13 kts"
								ng-model="vesselMasterBean.fomeCons13Kts" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> FO ME Cons @ 14 kts
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="FOMECons14kts" friendly-name="FO ME Cons @ 14 kts"
								ng-model="vesselMasterBean.fomeCons14Kts" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> FO ME Cons @ 15 kts
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="FOMECons15kts" friendly-name="FO ME Cons @ 15 kts"
								ng-model="vesselMasterBean.fomeCons15Kts" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> FO ME Cons @ 16 kts
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="FOMECons16kts" friendly-name="FO ME Cons @ 16 kts"
								ng-model="vesselMasterBean.fomeCons16Kts" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> FO ME Cons @ 17 kts
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="FOMECons17kts" friendly-name="FO ME Cons @ 17 kts"
								ng-model="vesselMasterBean.fomeCons17Kts" validation="required">
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO ME Cons @ 18 kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.fomeCons18Kts" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Fuel Oil Type </label>
						<div class="col-md-6 ">
							<selectivity list="fuelTypeList" validation="required"
								property="vesselMasterBean.foType" id="fuelOilType"
								ng-model="vesselMasterBean.foType" name="fuelOilType"
								form-name="vesselMasterBeanForm" friendly-name="FuelOilType"></selectivity>
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Fuel Oil CST <span
							style="color: red;">*</span>
						</label>
						<div class="col-md-6 ">
							<selectivity list="fuelOilCstList" validation="required"
								property="vesselMasterBean.fuelOilCst" id="fuelOilCst"
								ng-model="vesselMasterBean.fuelOilCst" name="fuelOilCst"
								form-name="vesselMasterBeanForm" friendly-name="fuelOilCst"></selectivity>
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> No of Crew </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm" name="noOfCrew"
								friendly-name="No of Crew" ng-model="vesselMasterBean.noOfCrew"
								placeholder="0" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Per Aux Cons @ Sea
						</label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="perAuxConsSea" friendly-name="Per Aux Cons @ Sea"
								ng-model="vesselMasterBean.perAuxConsSea" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> MGO Cons @ Sea </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="mgoConsSea" friendly-name="MGO Cons @ Sea"
								ng-model="vesselMasterBean.mgoConsSea" validation="required">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Port Cons Idling </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="portConsIdling" friendly-name="Port Cons Idling"
								ng-model="vesselMasterBean.portConsIdling" validation="required">
						</div>
					</div>


				</fieldset>
			</div>
			<div class="col-sm-12 col-md-4 col-lg-4">
				<fieldset>
					<div class="form-group">
						<label class="col-md-6 control-label"> Port Cons With
							Cranes </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="portConsumptionWithCranes"
								friendly-name="Port Cons With Cranes"
								ng-model="vesselMasterBean.portConsWithCranes">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Port Cons Without
							Cranes </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="portConsumptionWithOutCranes"
								friendly-name="Port Cons Without Cranes"
								ng-model="vesselMasterBean.portConsWithoutCranes">
						</div>
					</div>

					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 8 kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons8Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 9 kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons9Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 10
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons10Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 11
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons11Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 12
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons12Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 13
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons13Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 14
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons14Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 15
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons15Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 16
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons16Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 17
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons17Kts" />
						</div>
					</div>
					<div class="form-group" >
						<label class="col-md-6 control-label">FO Port Cons @ 18
							kts</label>
						<div class="col-md-6">
							<input type="text" class=" form-control input-sm"
								ng-model="vesselMasterBean.foPortCons18Kts" />
						</div>
					</div>

					<div class="form-group">
						<label class="col-md-6 control-label"> MGO Cons @ Port </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="mgoConsPort" friendly-name="MGO Cons @ Port"
								ng-model="vesselMasterBean.mgoConsPort">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Per Reefer Cons @
							Sea </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="perReeferConsSea" friendly-name=" Per Reefer Cons @ Sea"
								ng-model="vesselMasterBean.perReeferConsSea">
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Per Reefer Cons @
							Port </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="perReeferConsPort" friendly-name="Per Reefer Cons @ Port"
								ng-model="vesselMasterBean.perReeferConsPort">
						</div>
					</div>
					<!-- <div class="form-group">
      <label class="col-md-6 control-label">
       Vessel Speed
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="vesselSpeed" friendly-name="Vessel Speed"
        ng-model="vesselMasterBean.vesselSpeed" placeholder="0.00" validation="required"  />
      </div>
     </div> -->
					<div class="form-group">
						<label class="col-md-6 control-label"> High Cube Load </label>
						<div class="col-md-6">
							<input type="text" class="form-control input-sm"
								name="highCubeLoad" friendly-name="High Cube Load"
								ng-model="vesselMasterBean.highCubeLoad" />
						</div>
					</div>
					<!-- <div class="form-group">
      <label class="col-md-6 control-label">
       SWL of Capacity
      
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name=" SWLofCapacity" friendly-name="SWL of Capacity"
        ng-model="vesselMasterBean.swlOfCapacity" placeholder="0"  />
      </div>
     </div> -->
					<div class="form-group">
						<label class="col-md-6 control-label"> No Of Cranes </label>
						<div class="col-md-6">
							<input type="text" validation="integer|required"
								class="form-control input-sm" name="noOfCranes"
								friendly-name="No Of Cranes"
								ng-model="vesselMasterBean.noOfCranes" placeholder="0" />
						</div>
					</div>
					<div class="form-group">
						<label class="col-md-6 control-label"> Mobile Number </label>
						<div class="col-md-6">
							<input type="text" validation="integer|required"
								class="form-control input-sm" name="mobNo"
								friendly-name="Mobile Number" ng-model="vesselMasterBean.mobNo" />
						</div>
					</div>
				</fieldset>
			</div>
			<div class="col-sm-12">
				<fieldset>
					<legend style="border-bottom: 1px solid #ddd; margin-bottom: 15px;">Additional
						Details (For Contract)</legend>
					<div class="row">
						<!-- ROW 1: CONTRACT SPECIFICS (NEW) -->
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Shipbroker</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="shipbroker" friendly-name="Shipbroker"
										ng-model="vesselMasterBean.shipbroker" placeholder="" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Place of Agreement</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="agreementPlace" friendly-name="Place"
										ng-model="vesselMasterBean.agreementPlace" placeholder="" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Date of Agreement</label>
								<div class="col-md-7">
									<!-- Date Picker Structure based on BunkerRequest -->
									<div class="input-group input-append date" id="agreement_date">
										<ng-bs3-datepicker date-format="DD/MM/YYYY"
											ng-model="vesselMasterBean.agreementDate"
											ng-property="vesselMasterBean.agreementDate"
											id="agreementDateInput" />
										<!-- <input type="text" class="form-control input-sm" 
                                   name="agreementDate" 
                                   id="agreementDateInput"
                                   ng-model="vesselMasterBean.agreementDate" 
                                   ng-property="vesselMasterBean.agreementDate" 
                                   placeholder="dd/mm/yyyy" />  -->
										<!-- <span class="input-group-addon add-on"> 
                                <span class="glyphicon glyphicon-calendar"></span>
                            </span> -->
									</div>
								</div>
							</div>
						</div>

						<!-- ROW 2: VESSEL SPECS -->
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Service Speed</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="serviceSpeed" friendly-name="Service Speed"
										ng-model="vesselMasterBean.serviceSpeed"
										placeholder="e.g. 14 Knots" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Max Bunker Cap.</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="maxBunkerCapacity" friendly-name="Max Bunker Capacity"
										ng-model="vesselMasterBean.maxBunkerCapacity"
										placeholder="e.g. 1500 MT" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Bunker/Price on
									Delivery (Min.-Max.)</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="bunkerPriceDelivery" friendly-name="Price on Delivery"
										ng-model="vesselMasterBean.bunkerPriceDelivery" placeholder=""
										value="0" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Bunker/Price on
									Redelivery (Min.-Max.)</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="bunkerPriceRedelivery"
										friendly-name="Price on Redelivery"
										ng-model="vesselMasterBean.bunkerPriceRedelivery"
										placeholder="" value="0" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Place of Delivery</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="placeOfDelivery" friendly-name="Place of Delivery"
										ng-model="vesselMasterBean.placeOfDelivery" placeholder="" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Earliest Date of
									Delivery </label>
								<div class="col-md-7">
									<div class="input-group input-append date"
										id="earliestDateDelivery">
										<ng-bs3-datepicker date-format="DD/MM/YYYY"
											ng-model="vesselMasterBean.earliestDateDelivery"
											ng-property="vesselMasterBean.earliestDateDelivery" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label"> Latest Date of
									Delivery</label>
								<div class="col-md-7">
									<div class="input-group input-append date"
										id="latestDateDelivery">
										<ng-bs3-datepicker date-format="DD/MM/YYYY"
											ng-model="vesselMasterBean.latestDateDelivery"
											ng-property="vesselMasterBean.latestDateDelivery" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label"> Place of
									Redelivery</label>
								<div class="col-md-7">
									<div class="input-group input-append date"
										id="placeOfRedelivery">
										<input type="text" class="form-control input-sm"
											name="placeOfRedelivery" friendly-name="Place of Redelivery"
											ng-model="vesselMasterBean.placeOfRedelivery" placeholder="" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Period of Charter</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="periodOfCharter">
										<input type="text" class="form-control input-sm"
											name="periodOfCharter" friendly-name="Period of Charter"
											ng-model="vesselMasterBean.periodOfCharter" placeholder="" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Rate of Hire per
									Day</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="rateOfHire">
										<input type="text" class="form-control input-sm"
											name="rateOfHire" friendly-name="Rate of Hire per Day"
											ng-model="vesselMasterBean.rateOfHire" placeholder="" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label"> General Average</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="generalAverage">
										<input type="text" class="form-control input-sm"
											name="generalAverage" friendly-name=" General Average"
											ng-model="vesselMasterBean.generalAverage" placeholder="" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Law and
									Arbitration</label>
								<div class="col-md-7">
									<div class="input-group input-append date" id="lawArbitration">
										<input type="text" class="form-control input-sm"
											name="lawArbitration" friendly-name=" General Average"
											ng-model="vesselMasterBean.lawArbitration" placeholder="" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Brokerage
									Commission</label>
								<div class="col-md-7">
									<div class="input-group input-append date"
										id="brokerageCommision">
										<input type="text" class="form-control input-sm"
											name="brokerageCommision" friendly-name=" General Average"
											ng-model="vesselMasterBean.brokerageCommision" placeholder="" />
									</div>
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Trading Limits</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="tradingLimits" friendly-name="Trading Limits"
										ng-model="vesselMasterBean.tradingLimits"
										ng-init="vesselMasterBean.tradingLimits='International Navigating Limits (INL)'" />
								</div>
							</div>
						</div>

						<!-- ROW 3: INSURANCE -->
						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Insured Value</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="insuredValue" friendly-name="Insured Value"
										ng-model="vesselMasterBean.insuredValue"
										placeholder="e.g. 10,000,000 USD" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Owner P&I Club</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="ownersPIClub" friendly-name="Owner P&I Club"
										ng-model="vesselMasterBean.ownersPIClub" />
								</div>
							</div>
						</div>

						<div class="col-md-4">
							<div class="form-group">
								<label class="col-md-5 control-label">Charterer P&I Club</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="charterersPIClub" friendly-name="Charterer P&I Club"
										ng-model="vesselMasterBean.charterersPIClub" />
								</div>
							</div>
						</div>
					</div>
				</fieldset>
			</div>
		</div>
		<div class="form-actions">
			<div class="row">
				<div class="col-md-12">
					<button class="btn btn-success"
						ng-click="updateVesselRow(vesselMasterBean)" type="button">
						<i class="fa fa-save"></i> Update
					</button>
					<button class="btn btn-danger"
						ng-click="redirectToState('app.operations.charterhirestatement.list')"
						type="button">
						<i class="fa fa-close"></i> Cancel
					</button>
					<button class="btn btn-success"
						ng-click="generateDatas(vesselMasterBean)" type="button">
						<i class="fa fa-print"></i> CharterHire Agreement
					</button>
				</div>
			</div>
		</div>
	</form>
</div>