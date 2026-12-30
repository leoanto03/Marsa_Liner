<style>
table.dataTable thead .sorting:after {
	content: "";
}

select {
	-webkit-appearance: none;
	padding: 0;
	text-indent: 8px;
	padding: 0 !important;
}

.input-group-addon {
	display: none !important;
}

.form-control[disabled], .form-control[readonly], fieldset[disabled] .form-controlw
	{
	background-color: white !important;
	border: 0px !important;
}

.b-grey {
	border: 0px !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="vesselMasterForm" method="post" class="form-horizontal"
				novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
								<label class="col-md-6 control-label"> Vessel Code </label> <label
									class="col-md-1 control-label" ng-if="vesselMasterData.isEdit">{{vesselMasterData.vesselCode}}</label>
								<div class="col-md-6">
									<!-- <input type="text" class="form-control input-sm" name="vesselCode" ng-model="vesselMasterData.vesselCode"
          ng-if="!vesselMasterData.isEdit"  validation="required"  friendly-name="vesselCode" id="vesselCode"> -->
									<input type="text"
										class="form-control input-sm journalVoucher-textBox"
										ng-model="vesselMasterData.vesselCode"
										ng-if="!vesselMasterData.isEdit" friendly-name="Vessel Code"
										validation="required" id="vesselCode" typeahead-min-length='1'
										name="vesselCode"
										typeahead="r.vesselCode for r in vesselList | filter:$viewValue | limitTo:10" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Vessel Name </label>
								<div class="col-md-6">
									<input type="text"
										class="form-control journalVoucher-textBox input-sm"
										validation="required" friendly-name="Vessel Name"
										ng-model="vesselMasterData.vesselName" name="vessel Name"
										id="vesselName" typeahead-min-length='1'
										typeahead="r.vesselName as r.vesselName for r in vesselList | filter:$viewValue | limitTo:10" />
								</div>
							</div>
								<div class="form-group"
								ng-if="vesselMasterData.isFlag!='JV Operated' && vesselMasterData.isFlag!='Chartered - MARSALINER' && vesselMasterData.isFlag!='Owners - ThirdParty' && vesselMasterData.isFlag!='Owned - MARSALINER' && vesselMasterData.isFlag!='Owned - Chartered out' && vesselMasterData.isFlag!='Owners Trading' ">
								<label class="col-md-6 control-label"> Type Of Operation
								</label>
								<div class="col-md-6">
									<selectivity list="typeFlag" ng-model="vesselMasterData.isFlag"
										property="vesselMasterData.isFlag" id="isFlag" name="isFlag"
										validation="required" friendly-name="Type Of Operation"
										object="isFlag" form-name="vesselMasterForm"></selectivity>
								</div>
							</div>
							<div class="form-group"
								ng-if="vesselMasterData.isFlag=='JV Operated' || vesselMasterData.isFlag=='Chartered - MARSALINER' || vesselMasterData.isFlag=='Owners - ThirdParty' || vesselMasterData.isFlag=='Owned - MARSALINER' || vesselMasterData.isFlag=='Owned - Chartered out' || vesselMasterData.isFlag=='Owners Trading' ">
								<label class="col-md-6 control-label"> Type Of Operation
								</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										ng-model="vesselMasterData.isFlag">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Owners </label>
								<div class="col-md-6 inputGroupContainer">
									<!--           <selectivity list="ownerList" property="vesselMasterData.vendorCode" id="vendorCode" ng-model="vesselMasterData.vendorCode" name="vendorCode"  form-name="vesselMasterForm" friendly-name="Owners" validation="required"></selectivity>  -->
									<select class="form-control"
										ng-model="vesselMasterData.vendorCode"
										ng-options="owner.id as owner.text for owner in ownerList">
										<option value=""></option>
									</select>
								</div>
							</div>
							<div class="form-group">
									<label class="col-md-6 control-label"> Registry </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											ng-model="vesselMasterData.registry" name="registry" />
									</div>
								</div>
								<div class="form-group">
								<label for="inputPassword" class=" col-md-6 control-label">From
									Date </label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="from_date">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="vesselMasterData.fromDate"
											name="fromDate" id="fromDate" validation="required"
											friendly-name="From Date"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword" class="control-label col-md-6">To
									Date </label>
								<div class="col-md-6">
									<div class="input-group input-append date" id="to_date">
										<input type="text" class="form-control input-sm"
											placeholder="dd/mm/yyyy" ng-model="vesselMasterData.toDate"
											name="toDate" id="toDate" validation="required"
											friendly-name="To Date"> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> IMO Number </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										ng-model="vesselMasterData.imoNumber" validation="required"
										friendly-name="IMO Number" id="imoNumber" name="imoNumber">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Year of Built </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										ng-model="vesselMasterData.yearPlace" validation="required"
										id="yearPlace" friendly-name="Year/Place" name="yearPlace">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Gross Registered
									Tonnage(GRT) </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										ng-model="vesselMasterData.grossReg" name="grossReg"
										validation="required" friendly-name="Gross Registered Tonnage"
										validation="required" ng-pattern-restrict="{{decimalExp}}"
										style="text-align: left">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Net Registered
									Tonnage(NRT) </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										name="netRegdTonnage"
										ng-model="vesselMasterData.netRegdTonnage"
										friendly-name="Net Registered Tonnage"
										validation="threedecimalnumber|required"
										style="text-align: left">
								</div>
							</div>
								<div class="form-group">
									<label class="col-md-6 control-label"> DWT </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.dwt" name="DWT" />
									</div>
								</div>
							
							<div class="form-group">
									<label class="col-md-6 control-label"> Nominal Capacity in TEUs  </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.nominalTeus" name="Nominal Teus" />
									</div>
								</div>
								<div class="form-group">
								<label class="col-md-6 control-label">Effective capacity in TEUs @ 14 MT/TEU </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										name="vesselCapacity" friendly-name="vesselCapacity"
										validation="twodecimalnumber|required"
										ng-model="vesselMasterData.vesselCapacity"
										friendly-name=" Vessel Capacity@14 Tons(Teus)"
										style="text-align: left">
								</div>
							</div>
								<!-- 	RAM1 -->
							<!-- <div class="form-group">
								<label class="col-md-6 control-label"> No of Reefer
									Points </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										ng-model="vesselMasterData.noRefPoints" name="noRefPoints"
										validation="required" ng-pattern-restrict="{{numExp}}"
										friendly-name=" No of Refer Points" style="text-align: left">
								</div>
							</div>
							
								<div class="form-group">
								<label class="col-md-6 control-label"> Deck </label>

								<div class="col-md-6" ng-if="vesselMasterData.deck=='Y'">
									<input type="text" class="text-left form-control input-sm"
										value="On" name="deck">

								</div>
								<div class="col-md-6" ng-if="vesselMasterData.deck=='N'">
									<input type="text" class="text-left form-control input-sm"
										value="Under" name="deck">
								</div>


							</div>
								
							<div class="form-group">
									<label class="col-md-6 control-label"> Approved By </label>
									<div class="col-md-6">
										<input type="text"
											class="form-control input-sm" name="approvedByName"
											ng-model="vesselMasterData.approvedByName" />
									</div>
								</div>
							
							<div class="form-group">
						        <label class="col-md-6 control-label">
						         Chartered Type
						        </label>
						        <div class="col-md-6" ng-if="vesselMasterData.charteredType=='O'">
									<input type="text" class="text-left form-control input-sm"
										value="Owned" name="Owned">

								</div>
								<div class="col-md-6" ng-if="vesselMasterData.charteredType=='C'">
									<input type="text" class="text-left form-control input-sm"
										value="Chartered IN" name="Chartered IN">
								</div>
						     </div>

							
							<div class="form-group">
								<label class="col-md-6 control-label"> No Of Crew </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										name="noOfCrew" ng-model="vesselMasterData.noOfCrew"
										validation="required" friendly-name="No Of Crew" id="noOfCrew"
										ng-pattern-restrict="{{numExp}}" style="text-align: left">
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-6 control-label"> Gas Oil
									Capacity(MT) </label>
								<div class="col-md-6">
									<input type="text" validation="required" id="gasOilCapacity"
										class="text-right form-control input-sm" name="gasOilCapacity"
										ng-model="vesselMasterData.gasOilCapacity"
										ng-pattern-restrict="{{numExp}}"
										friendly-name="Gas Oil Capacity(MT)" style="text-align: left">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-6 control-label"> Crane Capacity </label>
								<div class="col-md-6">
									<input type="text" validation="required" id="craneCapacity"
										class="text-right form-control input-sm" name="craneCapacity"
										ng-model="vesselMasterData.craneCapacity"
										ng-pattern-restrict="{{numExp}}"
										friendly-name="Crane Capacity" style="text-align: left">
								</div>
							</div> -->
							
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset ng-disabled="viewDisable">
							
							<div class="form-group">
								<label class="col-md-6 control-label"> LOA / LBP (M) </label>
								<div class="col-md-6">
									<input type="text" class=" text-right form-control input-sm" name="loaLBP"
										friendly-name="LOA / LBP (M)" validation="required"
										ng-model="vesselMasterData.loaLBP">
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-6 control-label"> Beam (M) </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										ng-model="vesselMasterData.beam" name="beam"
										friendly-name="Beam" validation="twodecimalnumber|required"
										style="text-align: left">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Commercial Vessel Type </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm"
										ng-model="vesselMasterData.commVesselType" name="beam"
										friendly-name="Type Of Operation"validation="required"
										style="text-align: left">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Geared

								</label>

								<div class="col-md-6" ng-if="vesselMasterData.gear=='Y'">
									<input type="text" class="text-left form-control input-sm"
										value="Yes" name="gear">

								</div>
								<div class="col-md-6" ng-if="vesselMasterData.gear=='N'">
									<input type="text" class="text-left form-control input-sm"
										value="No" name="gear">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Active </label>
								<div class="col-md-6" ng-if="vesselMasterData.isActive==true">
									<input type="text" class="text-left form-control input-sm"
										value="Yes" name="isActive">

								</div>
								<div class="col-md-6" ng-if="vesselMasterData.isActive==false">
									<input type="text" class="text-left form-control input-sm"
										value="No" name="isActive">
								</div>
							</div>
							
							<div class="form-group">							
									<label class="col-md-6 control-label"> Call Sign </label>
									<div class="col-md-6">
										<input type="text" id="callSign"
											class="text-right form-control input-sm" name="callSign"
											ng-model="vesselMasterData.callSign" maxlength="20">
									</div>
								</div>
								<div class="form-group" >
									<label class="col-md-6 control-label"> Class </label>
									<div class="col-md-6">
										<!-- <input type="text" validation="required"  id="class"  friendly-name="class" class="text-right form-control input-sm"
	          name="class" ng-model="vesselMasterData.class" placeholder="0"> -->
										<select class="form-control input-sm"
											ng-model="vesselMasterData.classCode">
											<option value="ABS">American Bureau of Shipping</option>
											<option value="BV">Bureau Veritas</option>
											<option value="CCS">China Classification Society</option>
											<option value="CRS">Croatian Register of Shipping</option>
											<option value="DNV GL">Det Norske Veritas
												Germanischer Lloyd</option>
											<option value="IRS">Indian Register of Shipping</option>
											<option value="KR">Korean Register of Shipping</option>
											<option value="LR">Lloyd's Register</option>
											<option value="NK/ClassNK">Nippon Kaiji Kyokai</option>
											<option value="PRS">Polish Register of Shipping</option>
											<option value="RINA">Registro Italiano Navale</option>
											<option value="RS">Russian Maritime Register of
												Shipping</option>
										</select>
									</div>
								</div>
								<div class="form-group">
								<label class="col-md-6 control-label"> In port F.O
									Consum(MT) / Speed(KT) </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="In port F.O Consum(MT) / Speed(KT)"
										id="portFoConsumSpeed" class="text-right form-control input-sm"
										name="portFoConsumSpeed"
										ng-model="vesselMasterData.portFoConsumSpeed">
								</div>
							</div>
								
							<div class="form-group">
								<label class="col-md-6 control-label"> Steaming F.O
									Consum (MT) / Speed(KT) </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="Steaming F.O Consum (MT) / Speed(KT)"
										id="steamFoConsum" class="text-right form-control input-sm"
										name="steamFoConsum" ng-model="vesselMasterData.steamFoConsum">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Steaming Gas Oil
									Consumption Per Day </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="Steaming Gas Oil Consumption Per Day"
										id="steamGasOilConsumDay" class="text-right form-control input-sm"
										name="steamGasOilConsumDay"
										ng-model="vesselMasterData.steamGasOilConsumDay">
								</div>
							</div>
								<div class="form-group">
								<label class="col-md-6 control-label"> Summer Draft </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="Summer Draft" id="summerDraft"
										class="text-right form-control input-sm" name="summerDraft"
										ng-model="vesselMasterData.summerDraft">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> No Of Cranes </label>
								<div class="col-md-6">
									<input type="text" validation="required" id="noOfCranes"
										friendly-name=" No Of Cranes"
										class="text-right form-control input-sm" name="noOfCranes"
										ng-model="vesselMasterData.noOfCranes"
										ng-pattern-restrict="{{numExp}}" style="text-align: left">
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-6 control-label"> Vessel Service Speed </label>
								<div class="col-md-6">
									<input type="text" class="text-right form-control input-sm text-right"
										ng-model="vesselMasterData.vesselSpeed" name="Vessel Speed"
										friendly-name="Vessel Speed"
										validation="twodecimalnumber|required"
										style="text-align: left" />
								</div>
							</div>
							<div class="form-group">
									<label class="col-md-6 control-label"> Per Aux Cons @
										Sea </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="perAuxConsSea"
											ng-model="vesselMasterData.perAuxConsSea" />
									</div>
								</div>
							<!-- RAM2 -->
								
					<!-- 		<div class="form-group">
									<label class="col-md-6 control-label"> Created By </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="createdBy" ng-model="vesselMasterData.createdByName" />
									</div>
								</div>								
								<div class="form-group">
									<label class="col-md-6 control-label">  Approved Date </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="createdDate" ng-model="vesselMasterData.createdDate" />
									</div>
								</div>
							
							
							<div class="form-group">
								<label class="col-md-6 control-label"> Flag / Official
									Number </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										friendly-name="Flag / Official Number" validation="required"
										name="flagOfficialNumber"
										ng-model="vesselMasterData.flagOfficialNumber">
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-6 control-label"> Fresh Water
									Capacity (MT) </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="Fresh Water Capacity (MT)"
										id="freshWaterCapacity"
										class="text-right form-control input-sm"
										name="freshWaterCapacity"
										ng-model="vesselMasterData.freshWaterCapacity"
										ng-pattern-restrict="{{numExp}}" style="text-align: left">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-6 control-label"> In port Gas Oil
									Consumption Per Day </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="In port Gas Oil Consumption Per Day"
										id="portGasOilConsumDay" class="form-control input-sm"
										name="portGasOilConsumDay"
										ng-model="vesselMasterData.portGasOilConsumDay">
								</div>
							</div> -->
							
							
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset ng-disabled="viewDisable">
							<div class="form-group">
									<label class="col-md-6 control-label"> FO ME Cons @ 12
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons12kts"
											ng-model="vesselMasterData.fomeCons12Kts" />
									</div>
								</div>
									<div class="form-group">
									<label class="col-md-6 control-label"> FO ME Cons @ 13
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons13kts"
											ng-model="vesselMasterData.fomeCons13Kts" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label"> FO ME Cons @ 14
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons14kts"
											ng-model="vesselMasterData.fomeCons14Kts" maxlength="20" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label"> FO ME Cons @ 15
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons15kts"
											ng-model="vesselMasterData.fomeCons15Kts" />
									</div>
								</div>
									<div class="form-group">
									<label class="col-md-6 control-label"> FO ME Cons @ 16
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons16kts"
											ng-model="vesselMasterData.fomeCons16Kts" />
									</div>
								</div>
								
								
								<div class="form-group">
									<label class="col-md-6 control-label"> FO ME Cons @ 17
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons17kts"
											ng-model="vesselMasterData.fomeCons17Kts" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label"> Port Cons With
										Cranes </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="portConsumptionWithCranes"
											ng-model="vesselMasterData.portConsWithCranes" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label"> Per Reefer Cons
										@ Port </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="perReeferConsPort"
											ng-model="vesselMasterData.perReeferConsPort" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label"> Per Reefer Cons
										@ Sea </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="perReeferConsSea"
											ng-model="vesselMasterData.perReeferConsSea" maxlength="20" />
									</div>
								</div>
								<div class="form-group">
								<label class="col-md-6 control-label"> Fuel Oil CST </label>
								<div class="col-md-6 ">
									<select class="form-control"
										ng-model="vesselMasterData.fuelOilCst"
										ng-options="fuelOilCst.id as fuelOilCst.text for fuelOilCst in fuelOilCstList">
										<option value=""></option>
									</select>

								</div>
							</div>	
								<div class="form-group">
								<label class="col-md-6 control-label"> Fuel Oil Type </label>
								<div class="col-md-6 ">								
										<select class="form-control"
										ng-model="vesselMasterData.fuelOilType"
										ng-options="fuelOilType.id as fuelOilType.text for fuelOilType in fuelTypeList">
										<option value=""></option>
									</select>
								</div>
							</div>
							
							<div class="form-group">
									<label class="col-md-6 control-label">
										No of Reefer Points (On Deck) </label>
									<div class="col-md-6">
										<input type="text" validation="required|numeric"
											id="noRefPoints" class="text-right form-control input-sm"
											ng-model="vesselMasterData.noRefPoints" name="noRefPoints"
											validation="numeric" placeholder="0"
											friendly-name=" No of Refer Points on deck">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label">
										No of Reefer Points (On Deck) </label>
									<div class="col-md-6">
										<input type="text" validation="required|numeric"
											id="noRefPoints" class="text-right form-control input-sm"
											ng-model="vesselMasterData.noRefPoints" name="noRefPoints"
											validation="numeric" placeholder="0"
											friendly-name=" No of Refer Points on deck">
									</div>
								</div>
								
								
								
								 <div class="form-group">
        <label class="col-md-6 control-label">Purchase Date</label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="purchasedate">
          <input type="text" class="form-control input-sm" name="purchasedate" id="purchasedate" ng-model="vesselMasterData.purchasedate" placeholder='dd/mm/yyyy' />
          <span class="input-group-addon add-on">
           <span class="glyphicon glyphicon-calendar"></span>
          </span>
         </div>
        </div>
       </div>
								<!-- 	RAM3 -->
							<!-- <div class="form-group">
									<label class="col-md-6 control-label"> Created Date </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="createdDate" ng-model="vesselMasterData.createdDate" />
									</div>
								</div>
							
							
							<div class="form-group">
								<label class="col-md-6 control-label"> Summer DWT </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="Summer Dwt/Draft" id="summerDwtDraft"
										class="form-control input-sm" name="summerDwtDraft"
										ng-model="vesselMasterData.summerDwtDraft">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-6 control-label"> F.O Capacity (MT)

								</label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="F.O Capacity(MT)" id="foCapacity"
										class="text-right form-control input-sm" name="foCapacity"
										ng-model="vesselMasterData.foCapacity"
										ng-pattern-restrict="{{numExp}}" style="text-align: left">
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Gas Oil Type </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="Gas Oil Type" id="gasOilType"
										class="form-control input-sm" name="gasOilType"
										ng-model="vesselMasterData.gasOilType">
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-6 control-label"> High Cube Load </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name="High CubeLoad" id="highCubeLoad"
										class="form-control input-sm" name="highCubeLoad"
										ng-model="vesselMasterData.highCubeLoad" required>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> SWL of Capacity </label>
								<div class="col-md-6">
									<input type="text" validation="required"
										friendly-name=" SWL of Capacity" id="swlOfCranes"
										class="text-right form-control input-sm" name="swlOfCranes"
										ng-model="vesselMasterData.swlOfCranes"
										ng-pattern-restrict="{{numExp}}" style="text-align: left">
								</div>
							</div> -->
							
						</fieldset>
					</div>

			<!-- 		<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset ng-disabled="viewDisable">
								
								
								
								<div class="form-group">
									<label class="col-md-6 control-label"> SATC NO </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											ng-model="vesselMasterData.satcNo" name="satcNo" />
									</div>
								</div>
								
								
								
							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset ng-disabled="viewDisable">
							<div class="form-group">
									<label class="col-md-6 control-label"> Modified By </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="modifiedBy" ng-model="vesselMasterData.modifiedByName" />
									</div>
								</div>	
								<div class="form-group">
									<label class="col-md-6 control-label"> Modified Date </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="modifiedDate" ng-model="vesselMasterData.modifiedDate" />
									</div>
								</div>

							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset ng-disabled="viewDisable">
								
								<div class="form-group">
									<label class="col-md-6 control-label"> Port Cons
										Without Cranes </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm"
											name="portConsumptionWithOutCranes"
											ng-model="vesselMasterData.portConsWithoutCranes" />
									</div>
								</div>
								
								
								<div class="form-group">
									<label class="col-md-6 control-label"> Mobile Number </label>
									<div class="col-md-6">
										<input type="text" validation="integer"
											class="form-control input-sm" name="mobNo"
											ng-model="vesselMasterData.mobNo" />
									</div>
								</div>
								
							</fieldset>
						</div>
					</div> -->


				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-danger" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>