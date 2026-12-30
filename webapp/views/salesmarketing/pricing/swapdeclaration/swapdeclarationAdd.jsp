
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
			<form name="swapdeclaraForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Vessel Operator</label>
								<div class="col-md-7">

									<select ng-model="vessel" multiple="multiple" id="vessel_id"
										name="vessel_id"
										ng-options="option.id as option.text for option in vesselList">
									</select>




								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Swap Options</label>
								<div class="col-md-7">
									<input id="redRadio" type="radio"
										ng-model="swapDeclar.swapOption" value="P" />POL - POD Wise<br>  <input
										id="redRadio" type="radio" ng-model="swapDeclar.swapOption"
										value="L" /> Leg Wise<br>
										<input
										id="redRadio" type="radio" ng-model="swapDeclar.swapOption"
										value="R" /> Round Voyage<br>
										<input
										id="redRadio" type="radio" ng-model="swapDeclar.swapOption"
										value="S" /> Sector Wise
										
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="swapDeclar.validFrom" placeholder='dd/mm/yyyy' />
										<span class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Week</label>
								<div class="col-md-7">

									<select ng-model="week" multiple="multiple" id="week_id"
										name="week_id"
										ng-options="option.id as option.text for option in weekList">
									</select>
 
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="swapDeclar.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					
				</div>
				<label class="col-md-4 control-label"><b>SWAP PARTNER</b></label>
				<label class="col-md-5 control-label"><b>MARSALINER</b></label>
				<div class="" ng-repeat="(tIndex, table) in swapDeclar.charges">
				<div class="col-sm-7 col-md-7 col-lg-7" style="border:border-radius: 2%;
    border: 1px solid #81a5af;
    box-shadow: 3px 3px 5px 6px #ccc;margin-left:3%;">
					<table class="table table-striped b-t b-light">
						<!-- <tr ng-if = "!sectorwise">
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=1 class="width_10 text-center">Shipment</th>
							<th colspan=1 class="width_10 text-center">MARSALINER Voyage</th>
							<th colspan=1 class="width_10 text-center">SWAP Voyage</th>
							<th colspan=1 class=" width_10 text-center">POL</th>
							<th colspan=1 class=" width_10 text-center">POD</th>
							<th colspan=1 class="width_10 text-center">Leg Selection</th>
							<th colspan=1 class="width_10 text-center">Slot</th>
							<th colspan=1 class="width_10 text-center">Swap Vol</th>						 
							<th colspan=1 class="width_1"></th>
						</tr> -->
						
						<tr ng-if = "polpodwise">
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=2 class="width_10 text-center">Shipment</th>
							<th colspan=2 class=" width_10 text-center">POL</th>
							<th colspan=2 class=" width_10 text-center">POD</th>
							<th colspan=2 class="width_10 text-center">MARSALINER Vol</th>
							<th colspan=2 class="width_10 text-center">Slot</th>					 
							<th colspan=1 class="width_1"></th>
						</tr>
						
						<tr ng-if = "legwise">
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=2 class="width_10 text-center">Shipment</th>
							<th colspan=2 class="width_10 text-center">Leg Selection</th>
							<th colspan=2 class="width_10 text-center">MARSALINER Vol</th>
							<th colspan=2 class="width_10 text-center">Slot</th>					 
							<th colspan=1 class="width_1"></th>
						</tr>
						
						<tr ng-if = "voyagewise">
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=2 class="width_10 text-center">Shipment</th>
							<th colspan=2 class="width_10 text-center">MARSALINER Voyage</th>
							<th colspan=2 class="width_10 text-center">MARSALINER Vol</th>
							<th colspan=2 class="width_10 text-center">Slot</th>					 
							<th colspan=1 class="width_1"></th>
						</tr>
						
						<tr ng-if = "sectorwise">
							<th colspan=1 class="width_1 text-center"></th>
							<th colspan=2 class="width_10 text-center">Shipment</th>
							<th colspan=2 class="width_10 text-center">Sector</th>
							<th colspan=2 class="width_10 text-center">MARSALINER Vol</th>
							<!-- <th colspan=1 class="width_10 text-center">SWAP Voyage</th> -->
							<th colspan=2 class="width_10 text-center">Slot</th>
							<!-- <th colspan=1 class="width_10 text-center">Swap Vol</th>	 -->					 
							<th colspan=1 class="width_1"></th>
						</tr>
						
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
							ng-controller="swapdectableCtrl">
							
							<tr ng-if = "polpodwise">
							
								<td rowspan=2><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								
								<td colspan=2><selectivity list="shipmentList"
										property="row.shipment" id="shipment{{trIndex}}"
										ng-model="row.shipment" form-name="quotationForm"
										validation="required" name="shipment{{trIndex}}"></selectivity>
								</td>
								
								<td colspan=2><selectivity list="row.polList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol"
										form-name="quotationForm" name="pol{{trIndex}}"></selectivity>

								</td>
								
								<td colspan=2><selectivity list="row.polList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pod"
										form-name="quotationForm" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="pod{{trIndex}}"></selectivity></td>
										
								<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="gfsVol"
									id="gfsVol{{trIndex}}" ng-model="row.gfsVol" />
								</td>
										
								<td colspan=2><selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										form-name="quotationForm" validation="required"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="service{{trIndex}}"></selectivity></td>
								
								<td rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
							</tr>
							
							<tr ng-if = "legwise">
							
								<td rowspan=2><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								
								<td colspan=2><selectivity list="shipmentList"
										property="row.shipment" id="shipment{{trIndex}}"
										ng-model="row.shipment" form-name="quotationForm"
										validation="required" name="shipment{{trIndex}}"></selectivity>
								</td>
								
								<td colspan=2><select ng-model="row.legselect"
									class="form-control input-sm">
										<option value="01">----Select----</option>
										<option value="wb">West Bound(WB)</option>
										<option value="eb">East Bound(EB)</option>
										<option value="nb">North Bound(NB)</option>
										<option value="sb">South Bound(SB)</option>
								</select></td>
								
								<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="gfsVol"
									id="gfsVol{{trIndex}}" ng-model="row.gfsVol" />
								</td>
								
								<td colspan=2><selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										form-name="quotationForm" validation="required"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="service{{trIndex}}"></selectivity></td>
							
								<td rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
							</tr>
							
							<tr ng-if = "voyagewise">
								<td rowspan=2><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								<td colspan=2><selectivity list="shipmentList"
										property="row.shipment" id="shipment{{trIndex}}"
										ng-model="row.shipment" form-name="quotationForm"
										validation="required" name="shipment{{trIndex}}"></selectivity>
								</td>
								
								<td colspan=2><selectivity list="ssfVoyageListHole"
										property="row.ssfVoyage" id="ssfVoyage{{trIndex}}"
										ng-model="row.ssfVoyage" form-name="quotationForm"
										validation="required" name="ssfVoyage{{trIndex}}"></selectivity>
								</td>
								
								<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="gfsVol"
									id="gfsVol{{trIndex}}" ng-model="row.gfsVol" />
								</td>
								
								<td colspan=2><selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										form-name="quotationForm" validation="required"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="service{{trIndex}}"></selectivity></td>
								
								<td rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
							</tr>
							 
							
							<tr ng-if = "sectorwise">
								<td rowspan=2><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								<td colspan=2><selectivity list="shipmentList"
										property="row.shipment" id="shipment{{trIndex}}"
										ng-model="row.shipment" form-name="quotationForm"
										validation="required" name="shipment{{trIndex}}"></selectivity>
								</td>
								
								<td colspan=2><selectivity list="sectorList" ng-if = "sectorwise"
										property="row.sector" id="sector{{trIndex}}"
										ng-model="row.sector" form-name="quotationForm"
										validation="required" name="sector{{trIndex}}"></selectivity>
								</td>
								
								<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="gfsVol"
									id="gfsVol{{trIndex}}" ng-model="row.gfsVol" />
								</td> 
								
								<td colspan=2><selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										form-name="quotationForm" validation="required"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="service{{trIndex}}"></selectivity></td>
								<!-- <td><input type="text"
									class="form-control input-sm text-right" name="swapvoy"
									id="swapvoy{{trIndex}}" ng-model="row.swapvoy" /></td> -->
								
								<td rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td>
							</tr>
							<tr>
							 
							<!-- <td colspan=1 class=" text-center"><b>Swap WT</b></td>
							<td><input type="text"
									class="form-control input-sm text-right" name="swapWT"
									id="swapWT{{trIndex}}" ng-model="row.swapWT" /></td> -->
							<td colspan=1 class=" text-center"><b>Excess Rate</b></td>
									
								<td><input type="text"
									class="form-control input-sm text-right" name="excessRate"
									id="excessRate{{trIndex}}" ng-model="row.excessRate" /></td>
									<td colspan=1 class=" text-center"><b>DG</b></td>									
								<td><input type="text"
									class="form-control input-sm text-right" name="dg"
									id="dg{{trIndex}}" ng-model="row.dg" /></td>
								<td colspan=1 class=" text-center"><b>RF</b></td>									
								<td><input type="text"
									class="form-control input-sm text-right" name="rf"
									id="rf{{trIndex}}" ng-model="row.rf" /></td>
							</tr>
							<tr>
								<td colspan="10">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
							</tr>
						</tbody>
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
				<div class="col-sm-4 col-md-4 col-lg-4" style="border-radius: 3%;
    border-left: none;
    box-shadow: 3px 3px 5px 4px #CCC;background-color:#f5dbd5;margin-left:0.8%;">
					<table class="table " style="background-color:#f5dbd5;">
						<tr ng-if = "voyagewise">
							<th colspan=1 class="width_1 text-center"></th>
							<!--<th colspan=1 class="width_10 text-center">Shipment</th>
							<th colspan=1 class="width_10 text-center">MARSALINER Voyage</th> -->
							<th colspan=1 class="width_10 text-center">SWAP Voyage</th>
							<!-- <th colspan=1 class=" width_10 text-center">POL</th>
							<th colspan=1 class=" width_10 text-center">POD</th>
							<th colspan=1 class="width_10 text-center">Leg Selection</th>
							<th colspan=1 class="width_10 text-center">Slot</th> -->
							<th colspan=1 class="width_10 text-center">Swap Vol</th>
							<th colspan=1 class="width_1 text-center"></th>						 
							<!-- <th colspan=1 class="width_1"></th> -->
						</tr>
						
						<tr ng-if = "sectorwise">
							<th colspan=1 class="width_1 text-center"></th>
							<!-- <th colspan=1 class="width_10 text-center">Shipment</th>
							<th colspan=1 class="width_10 text-center">MARSALINER Voyage</th> -->
							<th colspan=1 class="width_10 text-center" ng-if = "sectorwise">SWAP Sector</th>
							<!-- <th colspan=1 class=" width_10 text-center">POL</th>
							<th colspan=1 class=" width_10 text-center">POD</th>
							<th colspan=1 class="width_10 text-center">Leg Selection</th>
							<th colspan=1 class="width_10 text-center">Slot</th> -->
							<th colspan=1 class="width_10 text-center">Swap Vol</th>
							<th colspan=1 class="width_1 text-center"></th>						 
							<!-- <th colspan=1 class="width_1"></th> -->
						</tr>
						
						<tr ng-if = "polpodwise">
						<th colspan=1 class="width_1 text-center"></th>
						<th colspan=2 class="width_10 text-center">Swap Vol</th>
						<th colspan=2 class="width_10 text-center">Swap WT</th>
						<th colspan=1 class="width_1 text-center"></th>
						</tr>
						
						<tr ng-if = "legwise">
						<th colspan=1 class="width_1 text-center"></th>
						<th colspan=2 class="width_10 text-center">Swap Vol</th>
						<th colspan=2 class="width_10 text-center">Swap WT</th>
						<th colspan=1 class="width_1 text-center"></th>
						</tr>
						
						<tbody ng-repeat="(trIndex, row) in table.chargesDetailsNew"
							ng-controller="swapdectableCtrl">
							 
							<tr ng-if = "voyagewise">
								 <td colspan=1><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								<!-- <td><selectivity list="shipmentList"
										property="row.shipment" id="shipment{{trIndex}}"
										ng-model="row.shipment" form-name="quotationForm"
										validation="required" name="shipment{{trIndex}}"></selectivity>


								</td>
								<td><selectivity list="ssfVoyageList"
										property="row.ssfVoyage" id="ssfVoyage{{trIndex}}"
										ng-model="row.ssfVoyage" form-name="quotationForm"
										validation="required" name="ssfVoyage{{trIndex}}"></selectivity>


								</td> -->
								
								<td colspan=1 style="background-color:#f5dbd5;"><selectivity list="ssfVoyageList"
										property="row.swapVoyage" id="swapVoyage{{trIndex}}"
										ng-model="row.swapVoyage" form-name="quotationForm"
										validation="required" name="swapVoyage{{trIndex}}" style="background-color:white;"></selectivity>


								</td>
								<!-- <td><selectivity list="row.polList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol"
										form-name="quotationForm" name="pol{{trIndex}}"></selectivity>

								</td>
								<td><selectivity list="row.polList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pod"
										form-name="quotationForm" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="pod{{trIndex}}"></selectivity></td>
								<td><select ng-model="row.legselect"
									class="form-control input-sm">
										<option value="01">----Select----</option>
										<option value="wb">West Bound(WB)</option>
										<option value="eb">East Bound(EB)</option>
										<option value="nb">North Bound(NB)</option>
										<option value="sb">South Bound(SB)</option>
								</select></td>
								<td><selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										form-name="quotationForm" validation="required"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="service{{trIndex}}"></selectivity></td> -->
								<td colspan=1><input type="text"
									class="form-control input-sm text-right" name="swapvoy"
									id="swapvoy{{trIndex}}" ng-model="row.swapvoy" /></td>
									
								<td colspan=1>
									<button ng-click="doubleshowTable1(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
							    </td>
								
								<!-- <td rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td> -->
							</tr>
							
							<tr ng-if = "polpodwise">
							<td colspan=1><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
							<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="swapvoy"
									id="swapvoy{{trIndex}}" ng-model="row.swapvoy" /></td>
							<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="swapWT"
									id="swapWT{{trIndex}}" ng-model="row.swapWT" /></td>
							<td colspan=1>
									<button ng-click="doubleshowTable1(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
							</td>
							</tr>
							
							<tr ng-if = "legwise">
							<td colspan=1><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
							<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="swapvoy"
									id="swapvoy{{trIndex}}" ng-model="row.swapvoy" /></td>
							<td colspan=2><input type="text"
									class="form-control input-sm text-right" name="swapWT"
									id="swapWT{{trIndex}}" ng-model="row.swapWT" /></td>
							<td colspan=1>
									<button ng-click="doubleshowTable1(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
							</td>
							</tr>
							
							<tr ng-if = "sectorwise">
								<td colspan=1><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								<!-- <td><selectivity list="shipmentList"
										property="row.shipment" id="shipment{{trIndex}}"
										ng-model="row.shipment" form-name="quotationForm"
										validation="required" name="shipment{{trIndex}}"></selectivity>


								</td>
								<td><selectivity list="ssfVoyageList"
										property="row.ssfVoyage" id="ssfVoyage{{trIndex}}"
										ng-model="row.ssfVoyage" form-name="quotationForm"
										validation="required" name="ssfVoyage{{trIndex}}"></selectivity>


								</td> -->
								
								<td colspan=1><selectivity list="sectorList" ng-if = "sectorwise"
										property="row.swapSector" id="swapSector{{trIndex}}"
										ng-model="row.swapSector" form-name="quotationForm"
										validation="required" name="swapSector{{trIndex}}"></selectivity>
								</td>


								<!-- </td> -->
								<!-- <td><selectivity list="row.polList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol"
										form-name="quotationForm" name="pol{{trIndex}}"></selectivity>

								</td>
								<td><selectivity list="row.polList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pod"
										form-name="quotationForm" name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="pod{{trIndex}}"></selectivity></td>
								<td><select ng-model="row.legselect"
									class="form-control input-sm">
										<option value="01">----Select----</option>
										<option value="wb">West Bound(WB)</option>
										<option value="eb">East Bound(EB)</option>
										<option value="nb">North Bound(NB)</option>
										<option value="sb">South Bound(SB)</option>
								</select></td>
								<td><selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										form-name="quotationForm" validation="required"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(Slot)'}}"
										name="service{{trIndex}}"></selectivity></td> -->
								<td colspan=1><input type="text"
									class="form-control input-sm text-right" name="swapvoy"
									id="swapvoy{{trIndex}}" ng-model="row.swapvoy" /></td>
									
								<td colspan=1>
									<button ng-click="doubleshowTable1(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
							    </td>
								
								<!-- <td rowspan=2>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
								</td> -->
							</tr>
							
							<tr ng-if = "sectorwise">
							 
							<td colspan=1 class=" text-center"><b>Swap WT</b></td>
							<td><input type="text"
									class="form-control input-sm text-right" name="swapWT"
									id="swapWT{{trIndex}}" ng-model="row.swapWT" /></td>
							<!-- <td colspan=1 class=" text-center"><b>Excess Rate</b></td>
									
								<td><input type="text"
									class="form-control input-sm text-right" name="excessRate"
									id="excessRate{{trIndex}}" ng-model="row.excessRate" /></td>
									<td colspan=1 class=" text-center"><b>DG</b></td>									
								<td><input type="text"
									class="form-control input-sm text-right" name="dg"
									id="dg{{trIndex}}" ng-model="row.dg" /></td>
								<td colspan=1 class=" text-center"><b>RF</b></td>									
								<td><input type="text"
									class="form-control input-sm text-right" name="rf"
									id="rf{{trIndex}}" ng-model="row.rf" /></td> -->
							</tr>
							
							<tr ng-if = "voyagewise">
							 
							<td colspan=1 class=" text-center"><b>Swap WT</b></td>
							<td><input type="text"
									class="form-control input-sm text-right" name="swapWT"
									id="swapWT{{trIndex}}" ng-model="row.swapWT" /></td>
							<!-- <td colspan=1 class=" text-center"><b>Excess Rate</b></td>
									
								<td><input type="text"
									class="form-control input-sm text-right" name="excessRate"
									id="excessRate{{trIndex}}" ng-model="row.excessRate" /></td>
									<td colspan=1 class=" text-center"><b>DG</b></td>									
								<td><input type="text"
									class="form-control input-sm text-right" name="dg"
									id="dg{{trIndex}}" ng-model="row.dg" /></td>
								<td colspan=1 class=" text-center"><b>RF</b></td>									
								<td><input type="text"
									class="form-control input-sm text-right" name="rf"
									id="rf{{trIndex}}" ng-model="row.rf" /></td> -->
							</tr>
                            <tr>
                               <td colspan="10">
									<div id="handsondivswap{{trIndex}}" style="display: none"
										ng-show="addindex1==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handsonswap{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
                            </tr>
								<!-- <tr>
								<td colspan="10">
									<div id="handsondiv{{trIndex}}" style="display: none"
										ng-show="addindex==trIndex">
										<div
											style="width: 100%; height: 200px; overflow: inherit; z-index: 9999999-trIndex;">
											<div id="handson{{trIndex}}" class="handsontable"></div>
										</div>
									</div>
								</td>
							</tr> -->
						</tbody>
					</table>
					<button ng-click="addRowNew(table)" class="btn btn-sm btn-info"
						ng-disabled="subForm.$invalid" type="button">
						<i class="fa fa-plus"></i>
					</button>
					<button ng-click="removeRowNew(table)" class="btn btn-sm btn-danger"
						ng-disabled="userForm{{$index}}.$invalid" type="button">
						<i class="fa  fa-trash-o"></i>
					</button>
				</div>
				
				</div>
				
				
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="onSubmit(swapdeclaraForm,swapDeclar)">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="onSubmit(swapdeclaraForm,swapDeclar)">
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