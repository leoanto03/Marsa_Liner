<style>
input[type=number]::-webkit-inner-spin-button, input[type=number]::-webkit-outer-spin-button
	{
	-webkit-appearance: none;
	margin: 0;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form name="vesselMasterForm" method="post" class="form-horizontal"
				novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										Vessel Code <span style="color: red;">*</span>
									</label> <label class="col-md-1 control-label"
										ng-if="vesselMasterData.isEdit">{{vesselMasterData.vesselCode}}</label>
									<div class="col-md-6">
										<input type="text"
											class="form-control input-sm journalVoucher-textBox"
											ng-model="vesselMasterData.vesselCode"
											ng-if="!vesselMasterData.isEdit" friendly-name="Vessel Code"
											validation="required|max_len:5" id="txtVesselCode"
											maxlength="5" name="vesselCode"
											data-ng-change="copied=vesselMasterData.vesselCode"
											form-name="vesselMasterForm"
											typeahead="r.vesselCode for r in vesselList | filter:$viewValue | limitTo:10 | concatVesselCode:$viewValue"
											typeahead-min-length="3" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										Vessel Name <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text"
											class="form-control journalVoucher-textBox input-sm"
											validation="required" friendly-name="Vessel Name"
											ng-model="vesselMasterData.vesselName" name="vesselName"
											id="vesselName" typeahead-min-length="3"
											typeahead="r.vesselName as r.vesselName for r in vesselList | filter:$viewValue | limitTo:10 | concatVesselName:$viewValue"
											maxlength="50" />
									</div>
								</div>

								<div class="col-md-1" ng-if="vesselMasterData.isEdit">
									<button
										style="color: blue; margin-left: 135%; padding-bottom: 7%;"
										ng-click=checkDate(vesselMasterData.vesselCode)
										title="Type Change - Logs">
										<i class="fa fa-info"></i>
									</button>
								</div>

								<div class="form-group">

									<label
										ng-if="!vesselMasterData.isEdit && !vesselMasterData.isDraft"
										class="col-md-6 control-label" style="color: red;">
										Type Of Operation<span style="color: red;">*</span>
									</label> <label ng-if="vesselMasterData.isDraft"
										class="col-md-6 control-label" style="color: red;">
										Type Of Operation<span style="color: red;"></span>
									</label> <label ng-if="vesselMasterData.isEdit"
										class="col-md-5 control-label" style="color: red;">
										Type Of Operation<span style="color: red;">*</span>
									</label>

									<div class="col-md-6"
										ng-if="!vesselMasterData.isEdit && !vesselMasterData.isDraft">
										<selectivity list="commercialtypeFlag"
											ng-model="vesselMasterData.isFlag"
											property="vesselMasterData.isFlag" id="isFlag" name="isFlag"
											validation="required" friendly-name="Type Of Operation"
											object="isFlag" form-name="vesselMasterForm"></selectivity>
									</div>
									<div class="col-md-6" ng-if="vesselMasterData.isEdit"
										style="margin-left: 50%; margin-top: -5%;">
										<selectivity list="commercialtypeFlag"
											ng-model="vesselMasterData.isFlag"
											property="vesselMasterData.isFlag" id="isFlag" name="isFlag"
											validation="required" friendly-name="Type Of Operation"
											object="isFlag" form-name="vesselMasterForm" disabled="false"></selectivity>
									</div>
									<div class="col-md-6" ng-if="vesselMasterData.isDraft ">
										<input type="text" class="form-control input-sm" id="isFlag"
											name="isFlag" validation="required"
											friendly-name="Type Of Operation"
											ng-model="vesselMasterData.isFlag" disabled>
									</div>
								</div>

								<div class="form-group"
									ng-if="checkType && vesselMasterData.isEdit">
									<label class="col-md-6 control-label" style="color: red;">From
										Date<span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<ng-bs3-datepicker
											data-ng-model="vesselMasterData.typFromDate"
											date-format="DD/MM/YYYY HH:mm" form-name="vesselMasterForm"
											name="typFromDate" id="typFromDate" validation="required"
											friendly-name="from Date" />
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										Owners <span style="color: red;">*</span>
									</label>
									<div class="col-md-6 inputGroupContainer">
										<selectivity list="ownerList" friendly-name="Owners"
											validation="required" property="vesselMasterData.vendorCode"
											id="vendorCode" ng-model="vesselMasterData.vendorCode"
											name="vendorCode" form-name="vesselMasterForm"
											friendly-name="Owners"></selectivity>
										<!-- <select chosen option="ownerList" ng-model="vesselMasterData.vendorCode" ng-options="owner.id as owner.text for owner in ownerList" name="owners"
	          friendly-name="Owners" validation="required">
	         </select>  -->
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										Registry <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" validation="required"
											friendly-name="Registry" id="registry"
											class="text-right form-control input-sm"
											ng-model="vesselMasterData.registry" name="registry"
											maxlength="20" />
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-6"
										style="color: red;">From Date* </label>

									<div class="col-md-6">

										<ng-bs3-datepicker data-ng-model="vesselMasterData.fromDate"
											name="fromDate" id="fromDate" friendly-name="From Date"
											id="from_date" name="fromDate" validation="required" />
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-6"
										style="color: red;">To Date* </label>

									<div class="col-md-6">

										<ng-bs3-datepicker data-ng-model="vesselMasterData.toDate"
											name="toDate" id="toDate" friendly-name="To Date"
											name="toDate" validation="required" />
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										IMO Number <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.imoNumber" validation="required"
											friendly-name="IMO Number" id="imoNumber" name="imoNumber"
											maxlength="20">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="text-right col-md-6 control-label"
										style="color: red;"> IMO Number <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.imoNumber" validation="required"
											friendly-name="IMO Number" id="imoNumber" name="imoNumber"
											maxlength="20">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Year of Built <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.yearPlace" validation="required"
											id="yearPlace" friendly-name="Year Of Built" name="yearPlace"
											maxlength="50">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Year of Built <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.yearPlace" id="yearPlace"
											validation="required" id="yearPlace"
											friendly-name="Year Of Built" name="yearPlace" maxlength="50">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Gross Registered Tonnage <br> (GRT) <span
										style="color: red;">*</span>
									</label>


									<div class="col-md-6">
										<input type="number" class="text-right form-control input-sm"
											style="height: 50px" placeholder="0" id="grossReg"
											ng-model="vesselMasterData.grossReg" name="grossReg"
											friendly-name="Gross Registered Tonnage"
											validation="required|numeric">
									</div>
								</div>


								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Gross Registered Tonnage <br> (GRT) <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="number" class="text-right form-control input-sm"
											style="height: 50px" id="grossReg"
											ng-model="vesselMasterData.grossReg" name="grossReg"
											friendly-name="Gross Registered Tonnage"
											validation="required|numeric">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Net Registered Tonnage <br>(NRT)<span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="number" class="text-right form-control input-sm"
											style="height: 50px" id="netRegdTonnage"
											name="netRegdTonnage"
											ng-model="vesselMasterData.netRegdTonnage"
											friendly-name="Net Registered Tonnage"
											validation="required|numeric">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Net Registered Tonnage <br>(NRT)<span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="number" class="text-right form-control input-sm"
											style="height: 50px" id="netRegdTonnage"
											name="netRegdTonnage"
											ng-model="vesselMasterData.netRegdTonnage"
											friendly-name="Net Registered Tonnage"
											validation="required|numeric">
									</div>
								</div>
								<!-- <div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Net Registered Tonnage(NRT) <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="number" class="text-right form-control input-sm"
											id="netRegdTonnage" name="netRegdTonnage"
											ng-model="vesselMasterData.netRegdTonnage"
											friendly-name="Net Registered Tonnage"
											validation="required|numeric">
									</div>
								</div> -->
								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										DWT <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" validation="required" friendly-name="Dwt"
											id="dwt" class="text-right form-control input-sm"
											ng-model="vesselMasterData.dwt" name="DWT" maxlength="20"
											ng-change="CheckDot()" ng-pattern-restrict="^[0-9\.]+$" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										Nominal Capacity in TEUs <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="number" validation="required|numeric"
											friendly-name="NominalTeus" id="nominalTeus"
											class="text-right form-control input-sm"
											ng-model="vesselMasterData.nominalTeus" name="nominalTeus"
											maxlength="20" placeholder="0" />
									</div>

								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Effective capacity in TEUs @ 14 MT/TEU <span
										style="color: red;">*</span>

									</label>
									<div class="col-md-6">
										<input type="number" class="text-right form-control input-sm"
											style="height: 50px" id="vesselCapacity"
											name="vesselCapacity" friendly-name="vesselCapacity"
											validation="required|numeric"
											ng-model="vesselMasterData.vesselCapacity"
											friendly-name="  Effective Capacity@14 Tons(Teus)">
									</div>
								</div>



								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Effective capacity in TEUs @ 14 MT/TEU <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="number" class="text-right form-control input-sm"
											id="vesselCapacity" name="vesselCapacity"
											validation="required|numeric"
											ng-model="vesselMasterData.vesselCapacity"
											friendly-name="  Effective Capacity@14 Tons(Teus)"
											placeholder="0">
									</div>
								</div>



								<div class="form-group">
									<label class="col-md-6 control-label"
										ng-if="vesselMasterData.isEdit" style="color: red;">
										Created By </label>
									<div class="col-md-6">
										<label class="col-md-12 control-label"
											ng-if="vesselMasterData.isEdit">{{vesselMasterData.createdByName}}</label>
										<!-- <input type="text" class="form-control input-sm"
											name="createdBy" ng-model="vesselMasterData.createdByName" /> -->
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label"
										ng-if="vesselMasterData.isEdit" style="color: red;">
										Approved By </label>
									<div class="col-md-6">
										<label class="col-md-12 control-label"
											ng-if="vesselMasterData.isEdit">{{vesselMasterData.createdByName}}</label>

									</div>
								</div>
								<!-- RAM1 -->

								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										LOA / LBP (M) <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											id="loaLBP" name="loaLBP" friendly-name="LOA / LBP (M)"
											validation="required" ng-model="vesselMasterData.loaLBP"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');"
											maxlength="20">
									</div>
								</div>





								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										LOA / LBP (M) <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											id="loaLBP" name="loaLBP" friendly-name="LOA / LBP (M)"
											validation="required" ng-model="vesselMasterData.loaLBP"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); this.value = this.value.replace(/(\..*)\./g, '$1');"
											maxlength="20">
									</div>
								</div>


								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Beam (M) <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" friendly-name="beam" id="beam"
											class="text-right form-control input-sm"
											ng-model="vesselMasterData.beam" placeholder="0" name="beam"
											friendly-name="Beam (M)" validation="required|numeric">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Beam (M) <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" friendly-name="beam" id="beam"
											class="text-right form-control input-sm"
											ng-model="vesselMasterData.beam" placeholder="0" name="beam"
											friendly-name="Beam" validation="required|numeric"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
											oninput="this.value = this.value.replace(/[^0-9.-]/g, ''); 
										this.value = this.value.replace(/(\..*)\./g, '$1');">
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										Commercial Vessel Type* </label>
									<div class="col-md-6">
										<selectivity list="commercialtypeFlag"
											ng-model="vesselMasterData.commVesselType"
											property="vesselMasterData.commVesselType"
											id="commVesselType" name="commVesselType"
											friendly-name="Type Of Operation" validation="required"
											form-name="vesselMasterForm"></selectivity>
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Geared <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" checked="checked" name="gear"
												ng-model="vesselMasterData.gear" value="Y" checked="checked">
												<i></i> Yes
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng-model="vesselMasterData.gear"
												value="N" checked="checked" name="gear"> <i></i> No
											</label>
										</div>
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: red;">
										Geared <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<div class="radio radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" checked="checked" name="gear"
												ng-model="vesselMasterData.gear" value="Y" checked="checked">
												<i></i> Yes
											</label>
										</div>
										<div class="radio  radio-inline">
											<label class="i-checks"> <input type="radio"
												class="radiobox style-0" ng-model="vesselMasterData.gear"
												value="N" checked="checked" name="gear"> <i></i> No
											</label>
										</div>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label" style="color: red;">
										Active <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<div class="checkbox">
											<label class="i-checks"> <input type="checkbox"
												id="isActive" class="checkbox style-0" name="isActive"
												ng-model="vesselMasterData.isActive"> <i></i>
											</label>
										</div>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label"
										ng-if="vesselMasterData.isEdit" style="color: red;">
										Created Date </label>
									<div class="col-md-6">
										<label class="col-md-12 control-label"
											ng-if="vesselMasterData.isEdit">{{vesselMasterData.createdDate}}</label>
										<!-- <input type="text" class="form-control input-sm"
											name="createdBy" ng-model="vesselMasterData.createdByName" /> -->
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label"
										ng-if="vesselMasterData.isEdit" style="color: red;">
										Approved Date </label>
									<div class="col-md-6">
										<label class="col-md-12 control-label"
											ng-if="vesselMasterData.isEdit">{{vesselMasterData.createdDate}}</label>

									</div>
								</div>




							</fieldset>
						</div>
						<!-- /col-sm-4, col-lg-4, col-lg-4 -->
						<div class="col-sm-12 col-md-4 col-lg-4">
							<fieldset>


								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Call Sign </label>
									<div class="col-md-6">
										<input type="text" friendly-name="Call Sign" id="callSign"
											class="text-right form-control input-sm" name="callSign"
											ng-model="vesselMasterData.callSign" maxlength="20">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Call Sign </label>
									<div class="col-md-6">
										<input type="text" id="callSign"
											class="text-right form-control input-sm" name="callSign"
											ng-model="vesselMasterData.callSign" maxlength="20">
									</div>
								</div>
								<div class="form-group" style="color: blue;">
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
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> In port F.O
										Consum (MT) / Speed (KT) </label>
									<div class="col-md-6">
										<input type="text"
											friendly-name="In port F.O Consum(MT) / Speed(KT)"
											style="height: 50px" id="portFoConsumSpeed"
											class="text-right form-control input-sm"
											name="portFoConsumSpeed"
											ng-model="vesselMasterData.portFoConsumSpeed" maxlength="50">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> In port F.O
										Consum (MT) / Speed (KT) </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											id="portFoConsumSpeed" name="portFoConsumSpeed"
											ng-model="vesselMasterData.portFoConsumSpeed" maxlength="50">
									</div>
								</div>

								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Steaming F.O
										Consum (MT) / Speed (KT) </label>
									<div class="col-md-6">
										<input type="text"
											friendly-name="Steaming F.O Consum (MT) / Speed(KT)"
											style="height: 50px" id="steamFoConsum"
											class="text-right form-control input-sm" name="steamFoConsum"
											ng-model="vesselMasterData.steamFoConsum" maxlength="50">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Steaming F.O
										Consum (MT) / Speed (KT) </label>
									<div class="col-md-6">
										<input type="text" id="steamFoConsum"
											class="text-right form-control input-sm" name="steamFoConsum"
											ng-model="vesselMasterData.steamFoConsum" maxlength="50">
									</div>
								</div>



								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Steaming Gas Oil
										Consumption Per Day </label>
									<div class="col-md-6">
										<input type="text"
											friendly-name="Steaming Gas Oil Consumption Per Day"
											style="height: 50px" id="steamGasOilConsumDay"
											class="text-right form-control input-sm"
											name="steamGasOilConsumDay"
											ng-model="vesselMasterData.steamGasOilConsumDay"
											maxlength="20">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Steaming Gas Oil
										Consumption Per Day </label>
									<div class="col-md-6">
										<input type="text" id="steamGasOilConsumDay"
											class="text-right form-control input-sm"
											name="steamGasOilConsumDay"
											ng-model="vesselMasterData.steamGasOilConsumDay"
											maxlength="20">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Summer Draft </label>
									<div class="col-md-6">
										<input type="number" validation="numeric"
											friendly-name="SummerDraft" id="summerDraft"
											class="text-right form-control input-sm" name="summerDraft"
											ng-model="vesselMasterData.summerDraft" maxlength="50"
											placeholder="0">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Summer Draft </label>
									<div class="col-md-6">
										<input type="number" validation="numeric" id="summerDraft"
											class="text-right form-control input-sm" name="summerDraft"
											ng-model="vesselMasterData.summerDraft" maxlength="50"
											placeholder="0">
									</div>
								</div>


								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> No Of Cranes </label>
									<div class="col-md-6">
										<input type="text" id="noOfCranes"
											friendly-name=" No Of Cranes"
											class="text-right form-control input-sm" name="noOfCranes"
											ng-model="vesselMasterData.noOfCranes" placeholder="0">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> No Of Cranes </label>
									<div class="col-md-6">
										<input type="text" id="noOfCranes"
											friendly-name=" No Of Cranes"
											class="text-right form-control input-sm" name="noOfCranes"
											ng-model="vesselMasterData.noOfCranes" placeholder="0">
									</div>
								</div>


								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Vessel Service
										Speed </label>
									<div class="col-md-6">
										<input type="text"
											class="text-right form-control input-sm text-right"
											ng-model="vesselMasterData.vesselSpeed" placeholder="0"
											name="Vessel Speed" friendly-name="Vessel Speed" />
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Vessel Service
										Speed </label>
									<div class="col-md-6">
										<input type="text"
											class="text-right form-control input-sm text-right"
											ng-model="vesselMasterData.vesselSpeed" placeholder="0"
											name="Vessel Speed" friendly-name="Vessel Speed" />
									</div>
								</div>





								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> Per Aux Cons @
										Sea </label>
									<div class="col-md-6">
										<input type="number" friendly-name="PerAuxConsSea"
											id="perAuxConsSea" class="text-right form-control input-sm"
											name="perAuxConsSea"
											ng-model="vesselMasterData.perAuxConsSea" />
									</div>
								</div>

								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO ME Cons @ 8
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.fomeCons8Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO ME Cons @ 9
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.fomeCons9Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO ME Cons @ 10
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.fomeCons10Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO ME Cons @ 11
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.fomeCons11Kts" />
									</div>
								</div>

								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> FO ME Cons @ 12
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons12kts"
											ng-model="vesselMasterData.fomeCons12Kts" maxlength="20" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> FO ME Cons @ 13
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons13kts"
											ng-model="vesselMasterData.fomeCons13Kts" maxlength="20" />
									</div>
								</div>





								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> FO ME Cons @ 14
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons14kts"
											ng-model="vesselMasterData.fomeCons14Kts" maxlength="20" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> FO ME Cons @ 15
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons15kts"
											ng-model="vesselMasterData.fomeCons15Kts" maxlength="20" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> FO ME Cons @ 16
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons16kts"
											ng-model="vesselMasterData.fomeCons16Kts" maxlength="20" />
									</div>
								</div>


								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> FO ME Cons @ 17
										kts </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="FOMECons17kts"
											ng-model="vesselMasterData.fomeCons17Kts" maxlength="20" />
									</div>
								</div>

								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO ME Cons @ 18
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.fomeCons18Kts" />
									</div>
								</div>

							</fieldset>
						</div>
						<!-- /col-sm-4, col-lg-4, col-lg-4 -->
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>

								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> Port Cons With
										Cranes </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="portConsumptionWithCranes"
											ng-model="vesselMasterData.portConsWithCranes" maxlength="20" />
									</div>
								</div>

								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 8
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons8Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 9
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons9Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 10
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons10Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 11
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons11Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 12
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons12Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 13
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons13Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 14
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons14Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 15
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons15Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 16
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons16Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 17
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons17Kts" />
									</div>
								</div>
								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label">FO Port Cons @ 18
										kts</label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											ng-model="vesselMasterData.foPortCons18Kts" />
									</div>
								</div>

								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> Per Reefer Cons
										@ Port </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="perReeferConsPort"
											ng-model="vesselMasterData.perReeferConsPort" maxlength="20" />
									</div>
								</div>



								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> Per Reefer Cons
										@ Sea </label>
									<div class="col-md-6">
										<input type="text" class="text-right form-control input-sm"
											name="perReeferConsSea"
											ng-model="vesselMasterData.perReeferConsSea" maxlength="20" />
									</div>
								</div>


								<div class="form-group" style="color: blue;">
									<label class="col-md-6 control-label"> Fuel Oil CST </label>
									<div class="col-md-6 ">
										<selectivity list="fuelOilCstList"
											property="vesselMasterData.fuelOilCst" id="fuelOilCst"
											ng-model="vesselMasterData.fuelOilCst" name="fuelOilCst"
											form-name="vesselMasterForm" friendly-name="fuelOilCst"></selectivity>
									</div>
								</div>

								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Fuel Oil Type </label>
									<div class="col-md-6">
										<selectivity list="fuelTypeList"
											property="vesselMasterData.fuelOilType" id="fuelOilType"
											ng-model="vesselMasterData.fuelOilType" name="fuelOilType"
											form-name="vesselMasterForm" friendly-name="FuelOilType"></selectivity>
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'"
									style="color: blue;">
									<label class="col-md-6 control-label"> Fuel Oil Type </label>
									<div class="col-md-6">
										<selectivity list="fuelTypeList"
											property="vesselMasterData.fuelOilType" id="fuelOilType"
											ng-model="vesselMasterData.fuelOilType" name="fuelOilType"
											form-name="vesselMasterForm" friendly-name="FuelOilType"></selectivity>
									</div>
								</div>

								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: blue;">
										No of Reefer Points <br> (On Deck)
									</label>
									<div class="col-md-6">
										<input type="text" validation="required|numeric"
											id="noRefPoints" class="text-right form-control input-sm"
											style="height: 50px" ng-model="vesselMasterData.noRefPoints"
											name="noRefPoints" validation="numeric" placeholder="0"
											friendly-name=" No of Refer Points on deck">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: blue;">
										No of Reefer Points <br>(On Deck)
									</label>
									<div class="col-md-6">
										<input type="text" validation="required|numeric"
											id="noRefPoints" class="text-right form-control input-sm"
											style="height: 50px" ng-model="vesselMasterData.noRefPoints"
											name="noRefPoints" validation="numeric" placeholder="0"
											friendly-name=" No of Refer Points on deck">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag != 'Third Party'">
									<label class="col-md-6 control-label" style="color: blue;">
										No of Reefer Points <br>(Under Deck)
									</label>
									<div class="col-md-6">
										<input type="text" validation="numeric" id="noRefPointsUnder"
											class="text-right form-control input-sm" style="height: 50px"
											ng-model="vesselMasterData.noRefPointsUnder"
											name="noRefPoints" validation="numeric" placeholder="0"
											friendly-name=" No of Refer Points under deck">
									</div>
								</div>
								<div class="form-group"
									ng-if="vesselMasterData.isFlag == 'Third Party'">
									<label class="col-md-6 control-label" style="color: blue;">
										No of Reefer Points <br>(Under Deck)
									</label>
									<div class="col-md-6">
										<input type="text" validation="numeric" id="noRefPointsUnder"
											style="height: 50px" class="text-right form-control input-sm"
											ng-model="vesselMasterData.noRefPointsUnder"
											name="noRefPointsUnder" placeholder="0"
											friendly-name=" No of Refer Points under deck">
									</div>
								</div>
								<div class="form-group"
									ng-if="userId=='M001' || userId=='E006' || userId=='E411' || userId=='E412' || userId=='E981' || userId=='E1007' || userId=='E1161' || userId=='E1280'">
									<label class="col-md-6 control-label" style="color: blue;">Vessel
										Email ID <br>(Commercial Purpose)
									</label>
									<div class="col-md-6">
										<textarea rows="1" cols="35" id="vesselEmailID"
											style="height: 50px" class="form-control input-sm"
											ng-model="vesselMasterData.vesselEmailID"
											name="vesselEmailID" friendly-name="Vessel Email ID"
											maxlength="200"></textarea>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-6 control-label">Purchase Date</label>
									<div class="col-md-6 inputGroupContainer">
										<div class="input-group input-append date" id="purchasedate">
											<input type="text" class="form-control input-sm"
												name="purchasedate" id="purcdate"
												ng-model="vesselMasterData.purchasedate"
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>

								<!-- 	RAM3 -->















								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Summer DWT </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name="Summer Dwt/Draft" -->
								<!-- 											id="summerDwtDraft" class="text-right form-control input-sm" -->
								<!-- 											name="summerDwtDraft" -->
								<!-- 											ng-model="vesselMasterData.summerDwtDraft" maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Summer DWT </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" id="summerDwtDraft" -->
								<!-- 											class="text-right form-control input-sm" -->
								<!-- 											name="summerDwtDraft" -->
								<!-- 											ng-model="vesselMasterData.summerDwtDraft" maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->

								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> F.O Capacity -->
								<!-- 										(MT) </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name="F.O Capacity(MT)" -->
								<!-- 											id="foCapacity" class="text-right form-control input-sm" -->
								<!-- 											name="foCapacity" ng-model="vesselMasterData.foCapacity" -->
								<!-- 											placeholder="0"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> F.O Capacity -->
								<!-- 										(MT) </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name="F.O Capacity(MT)" -->
								<!-- 											id="foCapacity" class="text-right form-control input-sm" -->
								<!-- 											name="foCapacity" ng-model="vesselMasterData.foCapacity" -->
								<!-- 											placeholder="0"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Gas Oil Type </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name="Gas Oil Type" -->
								<!-- 											id="gasOilType" class="text-right form-control input-sm" -->
								<!-- 											name="gasOilType" ng-model="vesselMasterData.gasOilType" -->
								<!-- 											maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Gas Oil Type </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" id="gasOilType" -->
								<!-- 											class="form-control input-sm" name="gasOilType" -->
								<!-- 											ng-model="vesselMasterData.gasOilType" maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->





								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> High Cube Load </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name="High CubeLoad" -->
								<!-- 											id="highCubeLoad" class="text-right form-control input-sm" -->
								<!-- 											name="highCubeLoad" ng-model="vesselMasterData.highCubeLoad" -->
								<!-- 											maxlength="20"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> High Cube Load </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" id="highCubeLoad" -->
								<!-- 											class="text-right form-control input-sm" name="highCubeLoad" -->
								<!-- 											ng-model="vesselMasterData.highCubeLoad" maxlength="20"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> SWL of Capacity -->
								<!-- 									</label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" "  friendly-name=" SWL of Capacity" -->
								<!-- 											id="swlOfCranes" class="text-right form-control input-sm" -->
								<!-- 											name="swlOfCranes" ng-model="vesselMasterData.swlOfCranes" -->
								<!-- 											placeholder="0"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> SWL of Capacity -->
								<!-- 									</label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name=" SWL of Capacity" -->
								<!-- 											id="swlOfCranes" class="text-right form-control input-sm" -->
								<!-- 											name="swlOfCranes" ng-model="vesselMasterData.swlOfCranes" -->
								<!-- 											placeholder="0"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->

								<!-- 								 <div class="form-group">
<!-- 	        <label class="col-md-6 control-label"> -->
								<!-- 	         Third Party -->
								<!-- 	        </label> -->
								<!-- 	        <div class="col-md-6"> -->
								<!-- 	         <div class="checkbox"> -->
								<!-- 	          <label class="i-checks"> -->
								<!-- 	           <input type="checkbox" class="checkbox style-0"  id="isFlag"  -->
								<!-- 	            name="isFlag" ng-model="vesselMasterData.isFlag"> -->
								<!-- 	           <i></i> -->
								<!-- 	          </label> -->
								<!-- 	         </div> -->
								<!-- 	        </div> -->
								<!-- 	       </div> -->


								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-6 control-label"> Chartered Type </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<div class="radio radio-inline"> -->
								<!-- 											<label class="i-checks"> <input type="radio" -->
								<!-- 												class="radiobox style-0" name="Chartered Type" -->
								<!-- 												id="charteredType" ng-model="vesselMasterData.charteredType" -->
								<!-- 												value="O"> <i></i> Owned -->
								<!-- 											</label> -->
								<!-- 										</div> -->
								<!-- 										<div class="radio  radio-inline" style="margin-left: 0px;"> -->
								<!-- 											<label class="i-checks"> <input type="radio" -->
								<!-- 												class="radiobox style-0" -->
								<!-- 												ng-model="vesselMasterData.charteredType" id="charteredType" -->
								<!-- 												value="C" name="Chartered Type1"> <i></i> Chartered -->
								<!-- 												IN -->
								<!-- 											</label> -->
								<!-- 										</div> -->
								<!-- 									</div> -->
								<!-- 								</div> -->

								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> No Of Crew </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											id="noOfCrew" name="noOfCrew" -->
								<!-- 											ng-model="vesselMasterData.noOfCrew" placeholder="0" -->
								<!-- 											friendly-name="No Of Crew"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> No Of Crew </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											id="noOfCrew" name="noOfCrew" -->
								<!-- 											ng-model="vesselMasterData.noOfCrew" placeholder="0" -->
								<!-- 											friendly-name="No Of Crew"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								 <div class="form-group" ng-if = "vesselMasterData.isFlag != 'Third Party'">
<!-- 	        <label class="col-md-6 control-label"> -->
								<!-- 	         Fuel Oil Type -->

								<!-- 	        </label> -->
								<!-- 	        <div class="col-md-6 "> -->
								<!-- 	          <selectivity list="fuelTypeList"  property="vesselMasterData.fuelOilType" id="fuelOilType" ng-model="vesselMasterData.fuelOilType"  -->
								<!-- 	           name="fuelOilType"  form-name="vesselMasterForm" friendly-name="FuelOilType"></selectivity>  -->
								<!-- 	      	        </div> -->
								<!-- 	       </div> -->



								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Gas Oil -->
								<!-- 										Capacity (MT) </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" id="gasOilCapacity" -->
								<!-- 											class="text-right form-control input-sm" -->
								<!-- 											name="gasOilCapacity" -->
								<!-- 											ng-model="vesselMasterData.gasOilCapacity" placeholder="0" -->
								<!-- 											friendly-name="Gas Oil Capacity(MT)"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Gas Oil -->
								<!-- 										Capacity (MT) </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" id="gasOilCapacity" -->
								<!-- 											class="text-right form-control input-sm" -->
								<!-- 											name="gasOilCapacity" -->
								<!-- 											ng-model="vesselMasterData.gasOilCapacity" placeholder="0"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->

								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Crane Capacity </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" id="craneCapacity" -->
								<!-- 											class="text-right form-control input-sm" name="craneCapacity" -->
								<!-- 											ng-model="vesselMasterData.craneCapacity" placeholder="0" -->
								<!-- 											friendly-name="Crane Capacity"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Crane Capacity </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" id="craneCapacity" -->
								<!-- 											class="text-right form-control input-sm" name="craneCapacity" -->
								<!-- 											ng-model="vesselMasterData.craneCapacity" placeholder="0" -->
								<!-- 											friendly-name="Crane Capacity"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-6 control-label"> SATC NO </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											ng-model="vesselMasterData.satcNo" name="satcNo" -->
								<!-- 											maxlength="20" /> -->
								<!-- 									</div> -->
								<!-- 								</div> -->



								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-6 control-label"> Commercial -->
								<!-- 										Category </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											name="comCategory" ng-model="vesselMasterData.comCategory" -->
								<!-- 											maxlength="250" /> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Flag / Official -->
								<!-- 										Number </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											friendly-name="Flag / Official Number" -->
								<!-- 											name="flagOfficialNumber" -->
								<!-- 											ng-model="vesselMasterData.flagOfficialNumber" -->
								<!-- 											id="flagOfficialNumber" maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Flag / Official -->
								<!-- 										Number </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											id="flagOfficialNumber" name="flagOfficialNumber" -->
								<!-- 											ng-model="vesselMasterData.flagOfficialNumber" maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Fresh Water -->
								<!-- 										Capacity (MT) </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name="Fresh Water Capacity (MT)" -->
								<!-- 											id="freshWaterCapacity" -->
								<!-- 											class="text-right form-control input-sm" -->
								<!-- 											name="freshWaterCapacity" -->
								<!-- 											ng-model="vesselMasterData.freshWaterCapacity" -->
								<!-- 											placeholder="0"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> Fresh Water -->
								<!-- 										Capacity (MT) </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" friendly-name="Fresh Water Capacity (MT)" -->
								<!-- 											id="freshWaterCapacity" -->
								<!-- 											class="text-right form-control input-sm" -->
								<!-- 											name="freshWaterCapacity" -->
								<!-- 											ng-model="vesselMasterData.freshWaterCapacity" -->
								<!-- 											placeholder="0"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->




								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag != 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> In port Gas Oil -->
								<!-- 										Consumption Per Day </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" -->
								<!-- 											friendly-name="In port Gas Oil Consumption Per Day" -->
								<!-- 											id="portGasOilConsumDay" -->
								<!-- 											class="text-right form-control input-sm" -->
								<!-- 											name="portGasOilConsumDay" -->
								<!-- 											ng-model="vesselMasterData.portGasOilConsumDay" -->
								<!-- 											maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group" -->
								<!-- 									ng-if="vesselMasterData.isFlag == 'Third Party'"> -->
								<!-- 									<label class="col-md-6 control-label"> In port Gas Oil -->
								<!-- 										Consumption Per Day </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											id="portGasOilConsumDay" name="portGasOilConsumDay" -->
								<!-- 											ng-model="vesselMasterData.portGasOilConsumDay" -->
								<!-- 											maxlength="50"> -->
								<!-- 									</div> -->
								<!-- 								</div> -->
								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-6 control-label"> Port Cons -->
								<!-- 										Without Cranes </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" class="text-right form-control input-sm" -->
								<!-- 											name="portConsumptionWithOutCranes" -->
								<!-- 											ng-model="vesselMasterData.portConsWithoutCranes" -->
								<!-- 											maxlength="20" /> -->
								<!-- 									</div> -->
								<!-- 								</div> -->


								<!-- 								<div class="form-group"> -->
								<!-- 									<label class="col-md-6 control-label"> Mobile Number </label> -->
								<!-- 									<div class="col-md-6"> -->
								<!-- 										<input type="text" validation="integer" -->
								<!-- 											class="text-right form-control input-sm" name="mobNo" -->
								<!-- 											ng-model="vesselMasterData.mobNo" maxlength="15" /> -->
								<!-- 									</div> -->
								<!-- 								</div> -->

							</fieldset>
						</div>
						<!-- /col-sm-4, col-lg-4, col-lg-4 -->
					</div>
					<!-- New fields from 'Vessel Approval' Screen  - Start -->


					<!-- <div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								
								  <div class="form-group" ng-if = "vesselMasterData.isflag == 'Third Party'">
			      <label class="col-md-6 control-label" style="color: red;">
			       Registry
			        <span style="color: red;">*</span>
			      </label>
			      <div class="col-md-6">
			       <input type="text" validation="required"  friendly-name="Registry" id="registry" class="form-control input-sm" ng-model="vesselMasterData.registry" name="registry" maxlength="20"/>
			      </div>
			   </div>
			   
								 <div class="form-group" ng-if = "vesselMasterData.nominalTeus == 'Third Party'">
			      <label class="col-md-6 control-label" style="color: red;">
			       Nominal Capacity in TEUs    
			        <span style="color: red;">*</span>
			      </label>
			      <div class="col-md-6">
			       <input type="text" validation="required"  friendly-name="NominalTeus" id="nominalTeus"class="form-control input-sm" ng-model="vesselMasterData.nominalTeus" name="Nominal Teus" maxlength="20"/>
			      </div>
			   </div>
								
								
							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>

							</fieldset>
						</div>

						<div class="col-sm-4 col-md-4 col-lg-4">
							<fieldset>
								
								
							</fieldset>
						</div>
					</div> -->
					<!-- New fields from 'Vessel Approval' Screen  - Endss -->
				</div>
				<!-- /row -->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<security:authorize access="hasRole('${form_code}_${approve}')">
								<button ng-if="vesselMasterData.isDraft" class="btn btn-success"
									type="button"
									ng-click="save(vesselMasterForm,vesselMasterData)">
									<i class="fa fa-save"></i> Approve
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
								<button
									ng-if="!vesselMasterData.isEdit && !vesselMasterData.isDraft"
									class="btn btn-success" type="button"
									ng-click="save(vesselMasterForm,vesselMasterData)">
									<i class="fa fa-save"></i> Save
								</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${delete}')">
								<button ng-if="vesselMasterData.isEdit" class="btn btn-success"
									type="button"
									ng-click="CheckTypeofOperation(vesselMasterForm,vesselMasterData)">
									<i class="fa fa-save"></i> Update
								</button>
							</security:authorize>

							<button class="btn btn-info" type="button"
								ng-if="!vesselMasterData.isEdit" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-primary" type="button"
								ng-if="vesselMasterData.isEdit" ng-click="reset1()">
								<i class="fa fa-undo"></i> Reset
							</button>


							<button type="reset" class="btn btn-danger" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>