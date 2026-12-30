<div class="panel-body">
	<div class="row book-widget-row">
		<div class="col-sm-12 col-md-4 col-lg-4">
			<fieldset>
				<div class="form-group">
					<label class="col-md-6 control-label"> Vessel Name </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.vesselName" name="vessel Name"
							friendly-name="Vessel Name" validation="required" readonly />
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
						<input type="text" class="form-control input-sm" maxlength="5"
							ng-model="vesselMasterBean.vesselCode" name="Vessel Code"
							friendly-name="Vessel Code" validation="required"
							ng-readonly="statusA||statusP" />
					</div>
				</div>
			</fieldset>

		</div>
		<div class="col-sm-12 col-md-4 col-lg-4">
			<fieldset></fieldset>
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
         <input type="checkbox" class="checkbox style-0" name="isThirdParty" ng-model="vesselMasterBean.thirdParty" ng-readonly="statusA||statusP">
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

						<!-- <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.owner" name="Owner" friendly-name="Owner"
validation="required" ng-readonly="statusA||statusP" /> -->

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
							object="isFlag" disabled="statusA||statusP"></selectivity>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> DWT </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.dwt" maxlength="20" name="DWT"
							friendly-name="DWT" validation="required"
							ng-readonly="statusA||statusP" ng-pattern-restrict="^[0-9\.]+$" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> GRT </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.grtNrt" maxlength="20" name="grtNrt"
							friendly-name="GRT/NRT" validation="required"
							ng-pattern-restrict="{{numExp}}" ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> NRT </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.netRegdTonnage" maxlength="20"
							name="netRegdTonnage" friendly-name="NRT" validation="required"
							ng-pattern-restrict="{{numExp}}" ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> LOA / LBP (M) </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.loaLbpM" maxlength="20" name="loaLBP"
							friendly-name="LOA / LBP (M)" validation="required"
							ng-readonly="statusA||statusP"
							ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
							oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');"
							maxlength="20">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Breadth </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.breadth" maxlength="20" name="breadth"
							friendly-name="Breadth" validation="required"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Summer DWT / Draft </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.summerDwtDraft" maxlength="50"
							name="summerDwtDraft" friendly-name="Summer DWT / Draft"
							validation="numeric" ng-readonly="statusA||statusP"
							ng-pattern-restrict="^\d+(?:\.\d{0,3})?$">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Registry </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.registry" name="registry"
							friendly-name="Registry" validation="required"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Class </label>
					<div class="col-md-6">
						<!-- <input type="text" class="form-control input-sm" ng-model="vesselMasterBean.cls" name="class" friendly-name="Class"
        validation="required" ng-readonly="statusA||statusP" /> -->
						<select class="form-control input-sm"
							ng-model="vesselMasterBean.cls" name="Class"
							friendly-name="Class" validation="required"
							ng-readonly="statusA||statusP">
							<option value="ABS">American Bureau of Shipping</option>
							<option value="BV">Bureau Veritas</option>
							<option value="CCS">China Classification Society</option>
							<option value="CRS">Croatian Register of Shipping</option>
							<option value="DNV GL">Det Norske Veritas Germanischer
								Lloyd</option>
							<option value="IRS">Indian Register of Shipping</option>
							<option value="KR">Korean Register of Shipping</option>
							<option value="LR">Lloyd's Register</option>
							<option value="NK/ClassNK">Nippon Kaiji Kyokai</option>
							<option value="PRS">Polish Register of Shipping</option>
							<option value="RINA">Registro Italiano Navale</option>
							<option value="RS">Russian Maritime Register of Shipping</option>
						</select>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> IMO Number </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.imoNumber" name="imoNumber"
							maxlength="20" friendly-name="IMO Number" validation="required"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Built </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.built" name="built"
							friendly-name="Built" maxlength="50" validation="required"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Nominal Teus </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.nominalTeus" name="Nominal Teus"
							maxlength="20" friendly-name="Nominal Teus"
							validation="required|numeric" ng-readonly="statusA||statusP"
							maxlength="20" placeholder="0"
							ng-pattern-restrict="^\d+(?:\.\d{0,3})?$">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Effective Teus @ 14
						tons </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.effectiveTeus" name="effectiveTeus"
							friendly-name="Effective Teus" validation="required"
							ng-pattern-restrict="{{numExp}}" ng-readonly="statusA||statusP">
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
								validation="required" ng-readonly="statusA||statusP"> <i></i>
								Yes
							</label>
						</div>
						<div class="radio  radio-inline">
							<label class="i-checks"> <input type="radio"
								class="radiobox style-0" name="gear"
								friendly-name="Geared/Non Geared"
								ng_model="vesselMasterBean.gearedString" value="N"
								validation="required" ng-readonly="statusA||statusP"> <i></i>
								No
							</label>
						</div>
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Reefer Capacity </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							ng-model="vesselMasterBean.reeferCapacity" name="reeferCapacity"
							friendly-name="Reefer Capacity" ng-pattern-restrict="{{numExp}}"
							validation="required" ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> SATC NO </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" maxlength="20"
							ng-model="vesselMasterBean.satcNo" name="satcNo"
							friendly-name="SATC No" validation="required"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Call Sign </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" name="callSign"
							maxlength="20" friendly-name="Call Sign"
							ng-model="vesselMasterBean.callSign" validation="required"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Crane Capacity </label>
					<div class="col-md-6">
						<input type="text" class="text-right form-control input-sm"
							name="craneCapacity" friendly-name="Crane Capacity"
							ng-disabled="vesselMasterBean.gearedString=='N'"
							ng-model="vesselMasterBean.craneCapacity" placeholder="0"
							ng-pattern-restrict="{{numExp}}" ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Flag / Official
						Number </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="flagOfficialNumber" friendly-name="Flag / Official Number"
							ng-model="vesselMasterBean.flagOfficialNumber"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Fresh Water Capacity
					</label>
					<div class="col-md-6">
						<input type="text" class="text-right form-control input-sm"
							name="freshWaterCapacity" friendly-name="Fresh Water Capacity"
							ng-model="vesselMasterBean.freshWaterCapacity" placeholder="0.00"
							ng-pattern-restrict="{{numExp}}" ng-readonly="statusA||statusP">
					</div>
				</div>
			</fieldset>
		</div>
		<div class="col-sm-12 col-md-4 col-lg-4">
			<fieldset>

				<div class="form-group">
					<label class="col-md-6 control-label">FO ME Cons @ 8 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons8kts" ng-model="vesselMasterBean.fomeCons8Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">FO ME Cons @ 9 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons9kts" ng-model="vesselMasterBean.fomeCons9Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">FO ME Cons @ 10 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons10kts" ng-model="vesselMasterBean.fomeCons10Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label">FO ME Cons @ 11 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons11kts" ng-model="vesselMasterBean.fomeCons11Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<div class="form-group">
					<label class="col-md-6 control-label"> FO ME Cons @ 12 kts
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons12kts" ng-model="vesselMasterBean.fomeCons12Kts"
							maxlength="20" friendly-name="FO ME Cons @ 12 kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> FO ME Cons @ 13 kts
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons13kts" friendly-name="FO ME Cons @ 13 kts"
							maxlength="20" ng-model="vesselMasterBean.fomeCons13Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> FO ME Cons @ 14 kts
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons14kts" friendly-name="FO ME Cons @ 14 kts"
							maxlength="20" ng-model="vesselMasterBean.fomeCons14Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> FO ME Cons @ 15 kts
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons15kts" friendly-name="FO ME Cons @ 15 kts"
							maxlength="20" ng-model="vesselMasterBean.fomeCons15Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> FO ME Cons @ 16 kts
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons16kts" friendly-name="FO ME Cons @ 16 kts"
							maxlength="20" ng-model="vesselMasterBean.fomeCons16Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> FO ME Cons @ 17 kts
					</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons17kts" friendly-name="FO ME Cons @ 17 kts"
							maxlength="20" ng-model="vesselMasterBean.fomeCons17Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<div class="form-group">
					<label class="col-md-6 control-label">FO ME Cons @ 18 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOMECons18kts" ng-model="vesselMasterBean.fomeCons18Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<div class="form-group">
					<label class="col-md-6 control-label">Company</label>
					<div class="col-md-6">
						<select class="form-control input-sm"
							ng-model="vesselMasterBean.company"
							ng-options="yr.id as yr.text for yr in companyList" name=company
							friendly-name="company" validation="required">
							<option value="">Select</option>
						</select>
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
						<input type="text" class="text-right form-control input-sm"
							name="noOfCrew" friendly-name="No of Crew"
							ng-model="vesselMasterBean.noOfCrew" placeholder="0"
							ng-pattern-restrict="{{numExp}}" ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Per Aux Cons @ Sea </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="perAuxConsSea" friendly-name="Per Aux Cons @ Sea"
							ng-model="vesselMasterBean.perAuxConsSea"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> MGO Cons @ Sea </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" name="mgoConsSea"
							friendly-name="MGO Cons @ Sea"
							ng-model="vesselMasterBean.mgoConsSea"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Port Cons Idling </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="portConsIdling" friendly-name="Port Cons Idling"
							ng-model="vesselMasterBean.portConsIdling"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Port Cons With
						Cranes </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="portConsumptionWithCranes"
							friendly-name="Port Cons With Cranes"
							ng-model="vesselMasterBean.portConsWithCranes"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Port Cons Without
						Cranes </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="portConsumptionWithOutCranes"
							friendly-name="Port Cons Without Cranes"
							ng-model="vesselMasterBean.portConsWithoutCranes"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> MGO Cons @ Port </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="mgoConsPort" friendly-name="MGO Cons @ Port"
							ng-model="vesselMasterBean.mgoConsPort"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Per Reefer Cons @
						Sea </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="perReeferConsSea" friendly-name=" Per Reefer Cons @ Sea"
							ng-model="vesselMasterBean.perReeferConsSea"
							ng-readonly="statusA||statusP">
					</div>
				</div>
			</fieldset>
		</div>
		<div class="col-sm-12 col-md-4 col-lg-4">
			<fieldset>


				<div class="form-group">
					<label class="col-md-6 control-label"> Per Reefer Cons @
						Port </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="perReeferConsPort" friendly-name="Per Reefer Cons @ Port"
							ng-model="vesselMasterBean.perReeferConsPort"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 8 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons8kts" ng-model="vesselMasterBean.foPortCons8Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 9 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 9 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons9kts" ng-model="vesselMasterBean.foPortCons9Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 10 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 10 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons10kts"
							ng-model="vesselMasterBean.foPortCons10Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 11 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 11 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons11kts"
							ng-model="vesselMasterBean.foPortCons11Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 12 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 12 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons12kts"
							ng-model="vesselMasterBean.foPortCons12Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 13 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 13 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons13kts"
							ng-model="vesselMasterBean.foPortCons13Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 14 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 14 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons14kts"
							ng-model="vesselMasterBean.foPortCons14Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 15 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 15 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons15kts"
							ng-model="vesselMasterBean.foPortCons15Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 16 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 16 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons16kts"
							ng-model="vesselMasterBean.foPortCons16Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 17 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 17 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons17kts"
							ng-model="vesselMasterBean.foPortCons17Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>

				<!-- FO Port Cons @ 18 kts -->
				<div class="form-group" >
					<label class="col-md-6 control-label">FO Port Cons @ 18 kts</label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm"
							name="FOPortCons18kts"
							ng-model="vesselMasterBean.foPortCons18Kts"
							ng-readonly="statusA||statusP">
					</div>
				</div>
				<!-- <div class="form-group">
      <label class="col-md-6 control-label">
       Vessel Speed
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name="vesselSpeed" friendly-name="Vessel Speed"
        ng-model="vesselMasterBean.vesselSpeed" placeholder="0.00" validation="required" ng-readonly="statusA||statusP" />
      </div>
     </div> -->
				<div class="form-group">
					<label class="col-md-6 control-label"> High Cube Load </label>
					<div class="col-md-6">
						<input type="text" class="form-control input-sm" maxlength="20"
							name="highCubeLoad" friendly-name="High Cube Load"
							ng-model="vesselMasterBean.highCubeLoad"
							ng-readonly="statusA||statusP" />
					</div>
				</div>
				<!-- <div class="form-group">
      <label class="col-md-6 control-label">
       SWL of Capacity
      
      </label>
      <div class="col-md-6">
       <input type="text" class="form-control input-sm" name=" SWLofCapacity" friendly-name="SWL of Capacity"
        ng-model="vesselMasterBean.swlOfCapacity" placeholder="0" ng-readonly="statusA||statusP" />
      </div>
     </div> -->
				<div class="form-group">
					<label class="col-md-6 control-label"> No Of Cranes </label>
					<div class="col-md-6">
						<input type="text" validation="integer"
							class="text-right form-control input-sm" name="noOfCranes"
							friendly-name="No Of Cranes"
							ng-model="vesselMasterBean.noOfCranes" placeholder="0"
							ng-pattern-restrict="{{numExp}}" ng-readonly="statusA||statusP"
							ng-disabled="vesselMasterBean.gearedString=='N'" />
					</div>
				</div>
				<div class="form-group">
					<label class="col-md-6 control-label"> Mobile Number </label>
					<div class="col-md-6">
						<input type="text" validation="integer"
							class="form-control input-sm" name="mobNo"
							friendly-name="Mobile Number" ng-model="vesselMasterBean.mobNo"
							ng-readonly="statusA||statusP" />
					</div>
				</div>
			</fieldset>
		</div>
	</div>
	<div class="form-actions">
		<div class="row">
			<div class="col-md-12">
				<button class="btn btn-info" type="submit"
					ng-click="saveVesselDetail()" ng-disabled="statusA||statusP">
					<i class="fa fa-save"></i> Save Draft
				</button>
				<button class="btn btn-success" type="submit"
					ng-click="submitVesselDetail()"
					ng-disabled="statusRA||statusA||statusP">
					<i class="fa fa-save"></i> Approve
				</button>
				<button class="btn btn-danger"
					ng-click="redirectToState('app.operations.vesselapproval.list')"
					type="button">
					<i class="fa fa-close"></i> Cancel
				</button>
			</div>
		</div>
	</div>
</div>
<script type="text/ng-template" id="popUpCheck">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">CONFIRMATION</div>
 <div class="panel-body">
  <div><h3>{{vesselMasterBean.message}}<h3></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="confirm()">
      <i class="fa fa-check"></i>
      Yes
     </button>
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      No
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>
<script type="text/ng-template" id="popUpMapped">
<div class="padding-0">
<div class="panel panel-default padding-0">
 <div class="panel-heading font-bold">Alert</div>
 <div class="panel-body">
  <div><h3>Vessel Code is already Mapped!<h3></div>
  <div class="form-actions">
   <div class="row">
    <div class="col-md-12">
     <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
      <i class="fa fa-close"></i>
      Close
     </button>
    </div>
   </div>
  </div>
 </div>
</div>
</div>
</script>