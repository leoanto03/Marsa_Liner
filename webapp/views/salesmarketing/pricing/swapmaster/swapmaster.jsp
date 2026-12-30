
<style>
.multiselect {
	width: 244px !important
}
selectivity > div {
background-color:white;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="SwapMasterCompForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">SWAP</label>
								<div class="col-md-7">
								
								<input type="text"
										class="form-control input-sm text-center" name="swapDec"
										id="swapDec" ng-model="swapmaster.swapDec" />

<!-- 									<selectivity list="vesselOperList" property="swapmaster.vesseloper" -->
<!-- 										id="vesseloper" ng-model="swapmaster.vesseloper" name="Vesseloper" -->
<!-- 										validation="required" friendly-name="vesseloper" -->
<!-- 										form-name="SwapMasterCompForm"></selectivity> -->

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Partners</label>
								<div class="col-md-7">
								
<!-- 								 <select id="partners" multiple="multiple" name="lpartners" -->
<!-- 										ng-model="swapmaster.lpartners" -->
<!-- 										ng-options="option.text for option in slotList" -->
<!-- 										data-dropdownmultiselect> -->
<!-- 										<option data-ng-repeat="option in slotList" -->
<!-- 											value="{{getpolId(option)}}" -->
<!-- 											data-ng-bind-template="{{option.lpartners}}"></option> -->
<!-- 									</select>  -->
									
									<select ng-model="swapmaster.lpartners" multiple="multiple"
										id="partners" name="partners"
										ng-options="option.id as option.text for option in slotList">
									</select>

<!-- 									<selectivity list="slotList" property="swapmaster.partners" -->
<!-- 										id="vesseloper" ng-model="swapmaster.partners" name="Partners" -->
<!-- 										validation="required" friendly-name="partners" -->
<!-- 										form-name="SwapMasterCompForm"></selectivity> -->

								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">SWAP Type</label>
								<div class="col-md-7">

									<selectivity list="swaptypeList" property="swapmaster.swapType"
										id="swapType" ng-model="swapmaster.swapType" name="swapType"
										validation="required" friendly-name="swapType"
										form-name="SwapMasterCompForm"></selectivity>

								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4" style="margin-top: 5.5%;">
					<fieldset>
						<div class="col-md-6">
							<button class="btn btn-success btn-sm" ng-click="addCycle()"
								type="button">
								<i class="fa fa-save"></i> Add Cycles
							</button>
						</div>
					</fieldset>
				</div>
				</div>
				<br>
	<div class="row" ng-if="show">
		<div class="col-md-12">
			<accordion close-others="true"> <accordion-group  ng-repeat='(trxIndex, objBean) in swapmaster.swapMasterList | orderBy:parseMasterCycle:true'>
			
			<accordion-heading>
            <button ng-if = "objBean.showMaster" ng-click="removeMasterCycle(trxIndex,swapmaster.swapMasterList)" style="background-color: red; color: white;" class="badge badge-info" type="button"
             data-toggle="tooltip" title="Remove Vessel"><i class="fa fa-trash" aria-hidden="true"></i></button>
            <span class="title-pos" style="margin-left: 1%;font-size: medium; color: white;" >{{objBean.masterCycle}}</span>
        	</accordion-heading>
			
			<div class="row">
		    	   <div class="col-sm-12 col-md-12 col-lg-12">
										<label class="col-md-3 control-label" style="margin-left: -18%;"> Cycle From </label>
										<div class="col-md-6">
											<input  property="objBean.cycleFrom" type = "number"
												id="cycleFrom" name="cycleFrom" ng-model="objBean.cycleFrom"
												friendly-name="cycleFrom">
										</div>
										<label class=" " style="margin-left: -56%;margin-top: 0.5%;"> Cycle To </label>
										<div class="col-md-6" style="margin-left: -31%;">
											<input  property="objBean.cycleTo" type = "number"
												id="cycleTo" name="cycleTo" ng-model="objBean.cycleTo"
												friendly-name="cycleTo">
										</div>
									</div>
									</div>
			<div class="col-sm-12">
							<br>
				<label class="col-md-3 control-label"><b>MARSALINER Operated Vessel</b></label>
				<label class="col-md-7 control-label"><b>Partner Operated Vessel</b></label>
				<br>
				<div class="" ng-repeat="(tIndex, table) in objBean.charges" style="margin-top: 2%;">
					<div class="col-sm-5 col-md-5 col-lg-5"
						style="border: border-radius: 2%; border: 1px solid #81a5af; box-shadow: 3px 3px 5px 6px #ccc; width: 49%;">
						<table class="table" style="background-color: cornsilk;" ng-repeat="(trIndex, row) in table.chargesDetails" ng-controller="swapMasterdectableCtrl">

							
							<tr>
								<th colspan=1><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" id="section{{trIndex}}">
											<i></i>
									</label></th>
								<th colspan=2 class="width_5 text-center">Sector</th>
								<th colspan=2 class=" width_5 text-center">Partner</th>
								<th colspan=2 class="width_5 text-center">Allocation To Partners</th>
								<th colspan=2 class=" width_5 text-center">45 - Teus Con.Fact.</th>
								<th colspan=3 class=" width_10 text-center">Payer to Map</th>
							</tr>

								<tr>

									<td rowspan=1></td>
									<td colspan=2><selectivity list="sectorList"
											property="row.gfssector" id="gfssector{{trIndex}}"
											ng-model="row.gfssector" form-name="SwapMasterCompForm"
											validation="required" name="gfssector{{trIndex}}"></selectivity>
									</td>

									<td colspan=2><selectivity list="slotList" property="row.gfsPartners"
										id="gfsPartners{{trIndex}}" ng-model="row.gfsPartners" name="gfsPartners{{trIndex}}"
										validation="required" friendly-name="gfsPartners"
										form-name="SwapMasterCompForm"></selectivity>

									</td>

									<td colspan=2><selectivity list="allocationList"
											property="row.gfsallocation" id="gfsallocation{{trIndex}}"
											ng-model="row.gfsallocation" form-name="SwapMasterCompForm"
											validation="required" name="gfsallocation{{trIndex}}"></selectivity>
									</td>

									<td colspan=2><selectivity list="con45List" property="row.gfscon45"
										id="gfscon45{{trIndex}}" ng-model="row.gfscon45" name="gfscon45{{trIndex}}"
										validation="required" friendly-name="gfscon45"
										form-name="SwapMasterCompForm"></selectivity></td>
										
									<td colspan=3><selectivity list="payerList" property="row.gfscustPay"
										id="gfscustPay{{trIndex}}" ng-model="row.gfscustPay" name="gfscustPay{{trIndex}}" friendly-name="gfsCustPay"
										form-name="SwapMasterCompForm"></selectivity>

									</td>

								</tr>
								
								<tr>
									<th colspan=1></th>
									<th colspan=2 class="width_5 text-center">Vessel</th>
									<th colspan=2 class="width_5 text-center">Teus</th>
									<th colspan=2 class="width_5 text-center">Tonnage</th>
									<th colspan=2 class="width_5 text-center">Per Ton TEU</th>
									<th colspan=3 class="width_5 text-center">Vessel Capacity</th>
								</tr>
								
							<tbody ng-repeat="(cIndex, obj) in row.vesselDet" ng-controller="vesseltableCtrl">
								<tr>
									<td colspan=1><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="obj.selectVessel" id="section{{cIndex}}">
											<i></i>
									</label></td>
									<td colspan=2>
									<select class="form-control input-sm" ng-model="obj.gfsVessel" 
														ng-options="sup.id as sup.text for sup in vesselList" id="gfsVessel{{cIndex}}" 
														ng-blur="getCapacity(trxIndex,tIndex,trIndex,cIndex,obj.gfsVessel)"></select>
									
<!-- 									<selectivity list="vesselList" -->
<!-- 											property="obj.gfsVessel" id="gfsVessel{{cIndex}}" -->
<!-- 											ng-model="obj.gfsVessel" name="gfsVessel{{cIndex}}"></selectivity> -->
											
								    </td>
									<td colspan=2><input type="text"
										class="form-control input-sm text-right" name="gfsteus"
										id="gfsteus{{cIndex}}" ng-model="obj.gfsteus" /></td>
									<td colspan=2><input type="text"
										class="form-control input-sm text-right" name="gfston"
										id="gfston{{cIndex}}" ng-model="obj.gfston"/></td>
									<td colspan=2><input type="text"
										class="form-control input-sm text-right" name="gfsperTeu"
										id="gfsperTeu{{cIndex}}" ng-model="obj.gfsperTeu" ng-blur="getPerteu(trxIndex,tIndex,trIndex,cIndex)" /></td>
									<td colspan=3><input type="text"
										class="form-control input-sm text-right" name="gfsVesselCap"
										id="gfsVesselCap{{cIndex}}" ng-model="obj.gfsVesselCap" /></td>
								</tr>
							</tbody>

							<tr>
								<th colspan=1 class="width_1 text-center"></th>
								<th colspan=2 class="">
									<button
										ng-click="addVesselDet(trxIndex,trIndex, row,'MARSALINER')"
										style="background-color: lawngreen; color: navy;"
										class="badge badge-info" type="button" data-toggle="tooltip"
										title="Add Vessel">
										<i class="fa fa-plus" aria-hidden="true"></i>Add Vessel
									</button>
								</th>
								<th colspan=2 class="">
									<button ng-click="removeVesselDet(trxIndex,trIndex, row,'MARSALINER')"
										style="background-color: red; color: white;"
										class="badge badge-info" type="button" data-toggle="tooltip"
										title="Remove Vessel">
										<i class="fa fa-trash" aria-hidden="true"></i> Remove Vessel</button>
								</th>
								<th colspan=6 class="width_8 text-center"></th>
							</tr>

							<tr  ng-if ="row.gfsallocation == 'POL-POD WISE'">
								<th colspan=1 class="width_1 text-center"></th>
								<th colspan=2 class="width_1 text-center">POL</th>
								<th colspan=2 class="width_10 text-center">POD</th>
								 <td colspan=2><button ng-click="addPol(row)" class="btn btn-sm btn-info"
							           ng-disabled="subForm.$invalid" type="button" style="border-radius: 31%;background-color: mediumblue;color: white !important;font-size: 11px;font-style: oblique;">
							           <i class="fa fa-plus"></i> Add Ports
						               </button></td>
						               <td colspan=2><button ng-click="removePol(row)" class="btn btn-sm btn-danger" ng-disabled="userForm{{$index}}.$invalid" type="button"
						               style="border-radius: 31%;font-size: 11px;font-style: oblique;background-color: chocolate;">
							           <i class="fa  fa-trash-o"></i> Remove Ports
						               </button></td>
							</tr>
								<tr ng-if ="row.gfsallocation == 'POL-POD WISE'" ng-repeat="(pIndex, objPol) in row.polPodList">
								<td colspan=1 class="width_1 text-center"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="objPol.selectPol" id="section{{pIndex}}">
											<i></i>
									</label></td>
								<td colspan=2><selectivity list="objPol.gfsPortList"
											property="objPol.gfspol" id="gfspol{{pIndex}}"
											ng-model="objPol.gfspol" form-name="SwapMasterCompForm"
											name="gfspol{{pIndex}}"></selectivity></td>

									<td colspan=2><selectivity list="objPol.gfsPortList"
											property="objPol.gfspod" id="gfspod{{pIndex}}"
											ng-model="objPol.gfspod" form-name="SwapMasterCompForm"
											name="gfspod{{pIndex}}"></selectivity></td>
											
								<td colspan=6 class="width_10 text-center"></td>
								</tr>
						</table>
						<button ng-click="addRow(table)" class="btn btn-sm btn-info"
							ng-disabled="subForm.$invalid" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeRow(table)" class="btn btn-sm btn-danger"
							ng-disabled="userForm{{$index}}.$invalid" type="button">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>
					<div class="col-sm-5 col-md-5 col-lg-5"
						style="border: border-radius: 2%; border: 1px solid #81a5af; box-shadow: 3px 3px 5px 6px #ccc;margin-left: 6%; width: 45%;">
						<table class="table" style="background-color: #f5dbd5;" ng-repeat="(trIndex, row) in table.chargesDetailsNew" ng-controller="swapMasterdectableCtrl">

							
							<tr>
								<th colspan=1 class="width_1 text-center"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="row.select" id="section{{trIndex}}">
											<i></i>
									</label></th>
								<th colspan=2>Sector</th>
								<th colspan=2>Partner</th>
								<th colspan=2>Allocation To Partners</th>
								<th colspan=2>45 - Teus Con.Fact.</th>
								<th colspan=3 class=" width_10 text-center">Vendor to map</th>
							</tr>

								<tr>

									<td rowspan=1></td>
									<td colspan=2><selectivity list="sectorList"
											property="row.nongfssector" id="nongfssector{{trIndex}}"
											ng-model="row.nongfssector" form-name="SwapMasterCompForm" name="nongfssector{{trIndex}}"></selectivity>
									</td>

									<td colspan=2><selectivity list="slotList" property="row.nongfsPartners"
										id="nongfsPartners{{trIndex}}" ng-model="row.nongfsPartners" name="nongfsPartners{{trIndex}}" friendly-name="nongfsPartners"
										form-name="SwapMasterCompForm"></selectivity>

									</td>

									<td colspan=2><selectivity list="allocationList"
											property="row.nongfsallocation" id="nongfsallocation{{trIndex}}"
											ng-model="row.nongfsallocation" form-name="SwapMasterCompForm" name="nongfsallocation{{trIndex}}"></selectivity>
									</td>

									<td colspan=2><selectivity list="con45List" property="row.nongfscon45"
										id="nongfscon45{{trIndex}}" ng-model="row.nongfscon45" name="nongfscon45{{trIndex}}" friendly-name="nongfscon45"
										form-name="SwapMasterCompForm"></selectivity></td>
										
										<td colspan=3><selectivity list="vendorList" property="row.nongfscustPay"
										id="nongfscustPay{{trIndex}}" ng-model="row.nongfscustPay" name="nongfscustPay{{trIndex}}" friendly-name="nonGfsCustPay"
										form-name="SwapMasterCompForm"></selectivity>

									</td>

								</tr>
								
								<tr>
									<th colspan=1 class="width_1 text-center"></th>
									<th colspan=2 class="width_1 text-center">Vessel</th>
									<th colspan=2 class="width_1 text-center">Teus</th>
									<th colspan=2 class="width_1 text-center">Tonnage</th>
									<th colspan=2 class="width_10 text-center">Per Ton TEU</th>
									<th colspan=3 class="width_10 text-center">Vessel Capacity</th>
								</tr>
								
							<tbody ng-repeat="(cIndex, obj) in row.vesselDetNew" ng-controller="vesseltableCtrlNew">
								<tr>
									<td colspan=1 class="width_1 text-center"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="obj.selectVessel" id="section{{cIndex}}">
											<i></i>
									</label></td>
									<td colspan=2>
									<select class="form-control input-sm" ng-model="obj.nongfsVessel" 
														ng-options="sup.id as sup.text for sup in vesselListNew" id="nongfsVessel{{cIndex}}" 
														ng-blur="getCapacity(trxIndex,tIndex,trIndex,cIndex,obj.nongfsVessel)"></select>
														
<!-- 								    <selectivity list="vesselListNew" -->
<!-- 											property="obj.nongfsVessel" id="nongfsVessel{{cIndex}}" -->
<!-- 											ng-model="obj.nongfsVessel" name="nongfsVessel{{cIndex}}"></selectivity> -->
											
									</td>
									<td colspan=2><input type="text"
										class="form-control input-sm text-right" name="nongfsteus"
										id="nongfsteus{{cIndex}}" ng-model="obj.nongfsteus" /></td>
									<td colspan=2><input type="text"
										class="form-control input-sm text-right" name="nongfston"
										id="nongfston{{cIndex}}" ng-model="obj.nongfston" /></td>
									<td colspan=2><input type="text"
										class="form-control input-sm text-right" name="nongfsperTeu"
										id="nongfsperTeu{{cIndex}}" ng-model="obj.nongfsperTeu" ng-blur="getPerteu(trxIndex,tIndex,trIndex,cIndex)"/></td>
									<td colspan=3><input type="text"
										class="form-control input-sm text-right" name="nongfsVesselCap"
										id="nongfsVesselCap{{cIndex}}" ng-model="obj.nongfsVesselCap" /></td>
								</tr>
							</tbody>

							<tr>
								<th colspan=1 class="width_1 text-center"></th>
								<th colspan=2 class="width_5 text-center">
									<button
										ng-click="addVesselDet(trxIndex,trIndex, row,'NONGFS')"
										style="background-color: lawngreen; color: navy;"
										class="badge badge-info" type="button" data-toggle="tooltip"
										title="Add Vessel">
										<i class="fa fa-plus" aria-hidden="true"></i> Add Vessel
									</button>
								</th>
								<th colspan=2 class="width_5 text-center">
									<button ng-click="removeVesselDet(trxIndex,trIndex, row,'NONGFS')"
										style="background-color: red; color: white;"
										class="badge badge-info" type="button" data-toggle="tooltip"
										title="Remove Vessel">
										<i class="fa fa-trash" aria-hidden="true"></i>Remove Vessel</button>
								</th>
								<th colspan=6 class="width_8 text-center"></th>
							</tr>

							<tr  ng-if ="row.nongfsallocation == 'POL-POD WISE'">
								<th colspan=1 class="width_1 text-center"></th>
								<th colspan=2 class="width_1 text-center">POL</th>
								<th colspan=2 class="width_10 text-center">POD</th>
								 <td colspan=2><button ng-click="addPolNew(row)" class="btn btn-sm btn-info"
							           ng-disabled="subForm.$invalid" type="button" style="border-radius: 31%;background-color: mediumblue;color: white !important;font-size: 11px;font-style: oblique;">
							           <i class="fa fa-plus"></i> Add Ports
						               </button></td>
						               <td colspan=2><button ng-click="removePolNew(row)" class="btn btn-sm btn-danger" ng-disabled="userForm{{$index}}.$invalid" type="button"
						               style="border-radius: 31%;font-size: 11px;font-style: oblique;background-color: chocolate;">
							           <i class="fa  fa-trash-o"></i> Remove Ports
						               </button></td>
							</tr>
								<tr ng-if ="row.nongfsallocation == 'POL-POD WISE'" ng-repeat="(pIndex, objPol) in row.polPodListNew">
								<td colspan=1 class="width_1 text-center"><label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="objPol.selectPol" id="section{{pIndex}}">
											<i></i>
									</label></td>
								<td colspan=2><selectivity list="objPol.nongfsPortList"
											property="objPol.nongfspol" id="nongfspol{{pIndex}}"
											ng-model="objPol.nongfspol" form-name="SwapMasterCompForm"
											name="nongfspol{{pIndex}}"></selectivity></td>

									<td colspan=2><selectivity list="objPol.nongfsPortList"
											property="objPol.nongfspod" id="nongfspod{{pIndex}}"
											ng-model="objPol.nongfspod" form-name="SwapMasterCompForm"
											name="nongfspod{{pIndex}}"></selectivity></td>
											
								     <td colspan=6 class="width_10 text-center"></td>
								</tr>
						</table>
						<button ng-click="addRowNew(table)" class="btn btn-sm btn-info"
							ng-disabled="subForm.$invalid" type="button">
							<i class="fa fa-plus"></i>
						</button>
						<button ng-click="removeRowNew(table)"
							class="btn btn-sm btn-danger"
							ng-disabled="userForm{{$index}}.$invalid" type="button">
							<i class="fa  fa-trash-o"></i>
						</button>
					</div>

				</div>
				</div>
			</accordion-group> </accordion>
		</div>
	</div>

				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="onSubmit(SwapMasterCompForm,swapmaster)">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="onSubmit(SwapMasterCompForm,swapmaster)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>