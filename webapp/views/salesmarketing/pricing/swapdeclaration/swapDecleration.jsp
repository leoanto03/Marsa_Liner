<style type="text/css">
.nav-justified>li, .nav-tabs.nav-justified>li {
	background-color: #3B8A8A;
}

.tab-content {
	padding: 0px !important;
}

.p-b-50 {
	padding-bottom: 50px !important;
}
.bootstrap-datetimepicker-widget{
 z-index:10000 !important;
}

.ngdialog.ngdialog-theme-plain .ngdialog-content {
     max-width: 100%;
    width: 75%;
    position: absolute;
    top: 20%;
    left: 7%;
    margin: 0 auto;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form"
		style="border: 0px solid Red">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<!--  <div class="panel-body"> -->
		<div class="panel-body">
			<div class="row book-widget-row">
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="form-group">
							<label class="col-md-2 control-label">Swap</label>
							<div class="col-md-4">
								<!-- 									<label class="col-md-3 control-label">{{swapDeclar.swapDec}}</label> -->
								<selectivity list="swapList" property="swapDeclar.swapDec"
									id="swapDec" ng-model="swapDeclar.swapDec" name="swapDec"
									validation="required" friendly-name="swapDec" disabled="true"></selectivity>
							</div>
						</div>
					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4" style="margin-left: -17%;">
					<fieldset>
						<div class="form-group">
							<label class="col-md-3 control-label">Swap Type</label>
							<div class="col-md-4">
								<!-- 								<label>{{swapDeclar.swapType}}</label> -->
								<selectivity list="swaptypeList" property="swapDeclar.swapType"
									id="swapType" ng-model="swapDeclar.swapType" name="swapType"
									validation="required" friendly-name="swapType" disabled="true"></selectivity>
							</div>
						</div>

					</fieldset>
				</div>
				<div class="col-sm-12 col-md-4 col-lg-4">
					<fieldset>
						<div class="col-md-6">
							<button class="btn btn-success btn-sm" ng-click="addCycle()"
								type="button">
								<i class="fa fa-save"></i> Add
							</button>
						</div>
					</fieldset>
				</div>

			</div>

		</div>
	</div>
	<br>
	<div class="row" ng-if="show">
		<div class="col-md-12">
		<accordion close-others="true"> <accordion-group  ng-repeat='(trxIndex, objBean) in swapDeclar.swapDeclarList | orderBy:parseMasterCycle:true'>
<!-- 		<accordion-group ng-repeat="(trxIndex, objBean) in swapDeclar.swapDeclarList | orderBy:'-getCycleNumber(objBean.gfsCycleFrom)'" heading="{{objBean.gfsCycleFrom}}"> -->
			
			<accordion-heading>
            <button ng-if = "objBean.showDeclar" ng-click="removeDeclarCycle(trxIndex,swapDeclar.swapDeclarList)" style="background-color: red; color: white;" class="badge badge-info" type="button"
             data-toggle="tooltip" title="Remove Vessel"><i class="fa fa-trash" aria-hidden="true"></i></button>
            <span class="title-pos" style="margin-left: 1%;font-size: medium;" >{{objBean.gfsCycleFrom}}</span>
        	</accordion-heading>
			
			<div class="col-sm-12">
				<%@ taglib prefix="security"
					uri="http://www.springframework.org/security/tags"%>
				<div class="wrapper-md">
					<div class="panel panel-default panel-default-form ">
						<div class="">
							<form name="swapdeclaraForm" class="form-horizontal" novalidate>
								<label class="col-md-6 control-label" style="margin-left: -20%;margin-top: -1%;"><b>MARSALINER Operated Vessel</b></label>
								 <label class="col-md-6 control-label" style="margin-left: 3%;margin-top: -1%;"><b>Partner Operated Vessel</b></label> 
								 <br>
								<div class="" ng-repeat="(tIndex, table) in objBean.charges"  style="margin-top: 2%;">
										<div class="col-sm-5 col-md-5 col-lg-5"
											style="border: border-radius: 2%; border: 1px solid #81a5af; box-shadow: 3px 3px 5px 6px #ccc; width: 47%;">
											<div class="" ng-repeat="(trIndex, row) in table.gfscharges"> 
												<table class="table" style="background-color: cornsilk;">
												<tr style="background-color: cornsilk;">
													<th colspan=1 class="width_1 text-center"></th>
													<th colspan=2 class="width_10 text-center">Partner</th>
													<th colspan=2 class="width_10 text-center"><input type="text"
															class="form-control input-sm text-right"
															name="gfsPartners" id="gfsPartners{{trIndex}}"
															ng-model="row.gfsPartners" ng-disabled="true" /></th>
															<th colspan=2 class="width_10 text-center">Allocation</th>
													<th colspan=2 class="width_10 text-center"><input type="text"
															class="form-control input-sm text-right"
															name="gfsallocation" id="gfsallocation{{trIndex}}"
															ng-model="row.gfsallocation" ng-disabled="true" /></th>
												</tr>
												</table>
												<table class="table" ng-repeat="(cIndex, obj) in row.chargesDetails">
												<tr>
													<th colspan=1 class="width_1 text-center"></th>
													<th colspan=2 class="width_10 text-center">Sector</th>
													<th colspan=2 class="width_10 text-center">Vessel</th>
													<th colspan=2 class=" width_10 text-center" >Vessel Capacity</th>
													<th colspan=2 class=" width_10 text-center" >Allocated Teus</th>
													<th colspan=1 class=" width_5 text-center" ng-if="objBean.newCycle"> </th>
												</tr>

												<tr>
													<td rowspan=1><label class="i-checks m-b-none">
															<input type="checkbox" ng-model="obj.select"
															id="section{{cIndex}}"> <i></i>
													</label></td>

													<td colspan=2><input type="text"
														class="form-control input-sm text-right" name="gfssector"
														id="gfssector{{cIndex}}" ng-model="obj.gfssector" ng-disabled="true" />
													</td>
													
													<td colspan=2>
<!-- 													<input type="text" -->
<!-- 														class="form-control input-sm text-right" name="gfsVessel" -->
<!-- 														id="gfsVessel{{cIndex}}" ng-model="obj.gfsVessel" ng-disabled="true" /> -->
														<select class="form-control input-sm" ng-model="obj.gfsVessel" 
														ng-options="sup.id as sup.text for sup in obj.gfsvesselList" id="gfsVessel{{cIndex}}" 
														ng-blur="fetchVesselDet(trxIndex, objBean,cIndex, obj,row.gfsPartners)"></select>
													</td>
													
													<td colspan=2><input type="text"
														class="form-control input-sm text-right" name="gfsVesselCap"
														id="gfsVesselCap{{cIndex}}" ng-model="obj.gfsVesselCap" ng-disabled="true" />
													</td>
													
													<td colspan=2><input type="text"
															class="form-control input-sm text-right" name="gfsteus"
															id="gfsteus{{cIndex}}" ng-model="obj.gfsteus" ng-disabled="true"/></td>
															
													<td colspan=1 ng-if="objBean.newCycle"></td>		
													
												</tr>
												
												
												<tr>
													<th colspan=1 class="width_1 text-center"></th>
													<th colspan=2 class="width_10 text-center">Voyage</th>
													<th colspan=2 class="width_5 text-center">Proforma Cost</th>
													<th colspan=2 class="width_10 text-center">Actual Cost</th>
													<th colspan=2 class="width_10 text-center">Swap Value</th>
													<th colspan=1 class="width_5 text-center" ng-if="objBean.newCycle"> </th>
												</tr>

												<tbody class="table" ng-repeat="(vIndex, objVoy) in obj.voyageDetails">
													<tr>
														<td rowspan=1><label class="i-checks m-b-none">
															<input type="checkbox" ng-model="objVoy.selectVessel"
															id="section{{vIndex}}"> <i></i>
													</label></td>
													    <td colspan=2><select class="form-control input-sm" ng-model="objVoy.gfsvoyage" 
														ng-options="sup.id as sup.text for sup in obj.voyageList" id="gfsvoyage{{vIndex}}" 
														ng-blur="fetchProformaActual(tIndex, table,trIndex, row,cIndex, obj,vIndex,objVoy, 'MARSALINER')"></select>
<!-- 													<selectivity list="ssfVoyageList" -->
<!-- 															property="row.gfsvoyage" id="gfsvoyage{{trIndex}}" -->
<!-- 															ng-model="row.gfsvoyage" ng-blur="fetchProformaActual(trIndex, row)" -->
<!-- 															name="gfsvoyage"></selectivity></td> -->
                                                        </td>
                                                        
													<td colspan=2 ng-if="!objVoy.BlankVoyage"><input
														type="text" class="form-control input-sm text-right"
														name="gfsproformaCost" id="gfsproformaCost{{vIndex}}"
														ng-model="objVoy.gfsproformaCost" ng-blur="fetchtot(tIndex, table,trIndex, row,cIndex, obj,vIndex,objVoy, 'MARSALINER')" /></td>
														
													<td colspan=2 ng-if="!objVoy.BlankVoyage"><input
														type="text" class="form-control input-sm text-right"
														name="gfsactualCost" id="gfsactualCost{{vIndex}}"
														ng-model="objVoy.gfsactualCost" /> </td>
														
													<td colspan=2 ng-if="!objVoy.BlankVoyage"><input type="text"
															class="form-control input-sm text-right"
															name="gfsswapValue" id="gfsswapValue{{vIndex}}" ng-blur="calculateGFSExcess(); calculateTot()"
															ng-model="objVoy.gfsswapValue" /></td>
															
													<td colspan=1 ng-if="objBean.newCycle && (objVoy.amtDiffFlag || (objVoy.gfsjv == '-' || objVoy.gfsjv == ''))">
														<button class="badge badge-info"  type="button"
															style="background-color: navy; color: darkorange !important;"
															ng-click="openPopup(trxIndex, objBean,trIndex, row,cIndex, obj,vIndex,objVoy,objBean.gfsCycleFrom)">
															<i class="fa fa-save"></i> JV Posting
														</button></td>
													<td colspan=1 ng-if="objBean.newCycle && (!objVoy.amtDiffFlag && (objVoy.gfsjv != '-' && objVoy.gfsjv != ''))"><span style="display: flex;justify-content: space-around;margin-top: 5%;font-style: normal;font-family: monospace;">{{objVoy.gfsjv}}</span></td>

													</tr>
													<tr ng-if="objVoy.BlankVoyage">
														<th colspan=1 class="width_1 text-center"></th>
														<th colspan=6 class="width_10 text-center">Compensation Remarks</th>
														<th colspan=2 class="width_5 text-center">Compensation Amount</th>
													</tr>
													<tr ng-if="objVoy.BlankVoyage">
														<td rowspan=1></td>
														<td colspan=6 class="width_10 text-center"><textarea
																data-ng-model="objVoy.gfscomments"
																id="gfscomments{{vIndex}}" name="gfscomments"
																class="form-control custom-scroll width_100 textareath"
																rows="2" maxlength="200" friendly-name="gfscomments"> </textarea></td>

														<td colspan=2 class="width_10 text-center"><input type="text"
															class="form-control input-sm text-right" name="gfsamount"
															ng-blur="calculateGFSExcess()" id="gfsamount{{vIndex}}"
															ng-model="objVoy.gfsamount" /></td>

													</tr>
												</tbody>
													<tr>
								                    <th colspan=1 class="width_1 text-center"></th>
							                    	<th colspan=2 class="width_2 text-center">
									                <button	ng-click="addVoyageDet(trIndex,cIndex,vIndex, obj,'MARSALINER')"
										            style="background-color: lawngreen; color: navy;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Add Voyage"><i class="fa fa-plus" aria-hidden="true"></i>Voyage</button>
								                    </th>
								                    <th colspan=2 class="width_2 text-center">
								                	<button ng-click="removeVoyageDet(trIndex,cIndex,vIndex, obj,'MARSALINER')"
										            style="background-color: red; color: white;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Remove Voyage"><i class="fa fa-trash" aria-hidden="true"></i>Voyage</button>
								                    </th>
								                    <th colspan=6 class="width_4 text-center"></th>
						                        	</tr>
											</table>
											<div style="display: flex;align-items: center;">
						                        
									                <button	ng-click="addVesselDet(trIndex,cIndex,row,'MARSALINER')"
										            style="background-color: lawngreen; color: navy;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Add Vessel"><i class="fa fa-plus" aria-hidden="true"></i>Vessel</button>
								                    
								                	<button ng-click="removeVesselDet(trIndex,cIndex,row,'MARSALINER')"
										            style="background-color: red; color: white;margin-left: 2%;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Remove Vessel"><i class="fa fa-trash" aria-hidden="true"></i>Vessel</button>
										            
										            <label class="col-md-6 control-label" style="margin-left: 8%;"><b>Partner Wise Total</b></label>
										              
											</div>
											<div class="col-sm-3">
										            <input type="text" ng-if="!objVoy.BlankVoyage" style="margin-left: 159%;margin-top: 0%;"
															class="form-control input-sm text-right"
															name="gfsProformaTot" id="gfsProformaTot{{trIndex}}" 
															ng-model="row.gfsProformaTot" />
															
															 <input type="text" ng-if="!objVoy.BlankVoyage" style="margin-left: 272%;margin-top: -17%;"
															class="form-control input-sm text-right"
															name="gfsActualTot" id="gfsActualTot{{trIndex}}" 
															ng-model="row.gfsActualTot" />
															
															 <input type="text" ng-if="!objVoy.BlankVoyage" style="margin-left: 381%;margin-top: -18%;"
															class="form-control input-sm text-right"
															name="gfsswapValueTot" id="gfsswapValueTot{{trIndex}}" 
															ng-model="row.gfsswapValueTot" /> <br>
															
											</div>
															<br>
											</div>
											<br>

										</div>
									<div class="col-sm-5 col-md-5 col-lg-5"
										style="border: border-radius: 2%; border: 1px solid #81a5af; box-shadow: 3px 3px 5px 6px #ccc; margin-left: 6%; width: 47%;">
										<div class=""  ng-repeat="(trIndex, row) in table.partnerscharges">
                                           <table class="table" style="background-color: #f5dbd5;">
												<tr>
													<th colspan=1 class="width_1 text-center"></th>
													<th colspan=2 class="width_10 text-center">Partner</th>
													<th colspan=2 class="width_10 text-center"><input type="text"
															class="form-control input-sm text-right"
															name="nongfsPartners" id="nongfsPartners{{trIndex}}"
															ng-model="row.nongfsPartners" ng-disabled="true" /></th>
															<th colspan=2 class="width_10 text-center">Allocation</th>
													<th colspan=2 class="width_10 text-center"><input type="text"
															class="form-control input-sm text-right"
															name="nongfsallocation" id="nongfsallocation{{trIndex}}"
															ng-model="row.nongfsallocation" ng-disabled="true" /></th>
												</tr>
												</table>
                                           <table class="table" ng-repeat="(cIndex, obj) in row.chargesDetailsNew">
												<tr>
													<th colspan=1 class="width_1 text-center"></th>
													<th colspan=2 class="width_10 text-center">Sector</th>
													<th colspan=2 class="width_10 text-center">Vessel</th>
													<th colspan=2 class=" width_10 text-center" >Vessel Capacity</th>
													<th colspan=2 class=" width_10 text-center" >Allocated Teus</th>
													<th colspan=2 class=" width_5 text-center" > </th>
												</tr>

												<tr>
													<td rowspan=1><label class="i-checks m-b-none">
															<input type="checkbox" ng-model="obj.select"
															id="section{{cIndex}}"> <i></i>
													</label></td>

													<td colspan=2><input type="text"
														class="form-control input-sm text-right" name="nongfssector"
														id="nongfssector{{cIndex}}" ng-model="obj.nongfssector" ng-disabled="true" />
													</td>
													
													<td colspan=2>
<!-- 													<input type="text" -->
<!-- 														class="form-control input-sm text-right" name="nongfsVessel" -->
<!-- 														id="nongfsVessel{{cIndex}}" ng-model="obj.nongfsVessel" ng-disabled="true" /> -->
													<select class="form-control input-sm" ng-model="obj.nongfsVessel" 
														ng-options="sup.id as sup.text for sup in obj.vesselList" id="nongfsVessel{{cIndex}}" 
														ng-blur="fetchVesselDetNew(trxIndex, objBean,cIndex, obj,row.nongfsPartners)"></select>
													</td>
													
													<td colspan=2><input type="text"
														class="form-control input-sm text-right" name="nongfsVesselCap"
														id="nongfsVesselCap{{cIndex}}" ng-model="obj.nongfsVesselCap" ng-disabled="true" />
													</td>
													
													<td colspan=2><input type="text"
															class="form-control input-sm text-right" name="nongfsteus"
															id="nongfsteus{{cIndex}}" ng-model="obj.nongfsteus" ng-disabled="true"/></td>

													<td colspan=1></td>

												</tr>
												
												
												<tr>
													<th colspan=1 class="width_1 text-center"></th>
													<th colspan=2 class="width_10 text-center">Voyage</th>
													<th colspan=2 class="width_5 text-center">Proforma Cost</th>
													<th colspan=2 class="width_10 text-center">Actual Cost</th>
													<th colspan=2 class="width_10 text-center">Swap Value</th>
													<th colspan=1 class="width_5 text-center"> </th>
												</tr>

												<tbody class="table" ng-repeat="(vIndex, objVoy) in obj.voyageDetailsNew">
													<tr>
														<td rowspan=1><label class="i-checks m-b-none">
															<input type="checkbox" ng-model="objVoy.selectVessel"
															id="section{{vIndex}}"> <i></i>
													</label></td>
													    <td colspan=2><select class="form-control input-sm" ng-model="objVoy.nongfsvoyage" 
														ng-options="sup.id as sup.text for sup in obj.voyageListNew" id="nongfsvoyage{{vIndex}}" 
														ng-blur="fetchProformaActual(tIndex, table,trIndex, row,cIndex, obj,vIndex,objVoy, 'NONGFS')"></select>
<!-- 													<selectivity list="ssfVoyageList" -->
<!-- 															property="row.gfsvoyage" id="gfsvoyage{{trIndex}}" -->
<!-- 															ng-model="row.gfsvoyage" ng-blur="fetchProformaActual(trIndex, row)" -->
<!-- 															name="gfsvoyage"></selectivity></td> -->
                                                        </td>

													<td colspan=2 ng-if="!objVoy.BlankVoyage"><input
														type="text" class="form-control input-sm text-right"
														name="nongfsproformaCost" id="nongfsproformaCost{{vIndex}}"
														ng-model="objVoy.nongfsproformaCost" /></td>

													<td colspan=2 ng-if="!objVoy.BlankVoyage"><input
														type="text" class="form-control input-sm text-right"
														name="nongfsactualCost" id="nongfsactualCost{{vIndex}}"
														ng-model="objVoy.nongfsactualCost" /> </td>
														
													<td colspan=2 ng-if="!objVoy.BlankVoyage"><input type="text"
															class="form-control input-sm text-right"
															name="nongfsswapValue" id="nongfsswapValue{{vIndex}}" ng-blur="calculateNONGFSExcess()"
															ng-model="objVoy.nongfsswapValue" /></td>
															
													<td colspan=1 ng-if="objBean.newCycle && (objVoy.amtDiffFlag || (objVoy.nongfsjv == '-' || objVoy.nongfsjv == ''))">
														<button class="badge badge-info"  type="button"
															style="background-color: navy; color: darkorange !important;"
															ng-click="openPopupPartner(trxIndex, objBean,trIndex, row,cIndex, obj,vIndex,objVoy,objBean.gfsCycleFrom)">
															<i class="fa fa-save"></i> JV Posting
														</button></td>
													<td colspan=1 ng-if="objBean.newCycle && (!objVoy.amtDiffFlag && (objVoy.nongfsjv != '-' && objVoy.nongfsjv != ''))"><span style="display: flex;justify-content: space-around;margin-top: 5%;font-style: normal;font-family: monospace;">{{objVoy.nongfsjv}}</span></td>
														
													</tr>
													<tr ng-if="objVoy.BlankVoyage">
														<th colspan=1 class="width_1 text-center"></th>
														<th colspan=6 class="width_10 text-center">Compensation
															Remarks</th>
														<th colspan=2 class="width_5 text-center">Compensation
															Amount</th>
													</tr>
													<tr ng-if="objVoy.BlankVoyage">
														<td rowspan=1></td>
													    <td colspan=6 class="width_10 text-center" ><textarea
																data-ng-model="objVoy.nongfscomments"
																id="nongfscomments{{vIndex}}" name="nongfscomments"
																class="form-control custom-scroll width_100 textareath"
																rows="2" maxlength="200" friendly-name="nongfscomments"> </textarea></td>

													<td colspan=2 class="width_10 text-center" ng-if="objVoy.BlankVoyage"><input type="text"
															class="form-control input-sm text-right" name="nongfsamount" ng-blur="calculateNONGFSExcess(); calculateTot(trIndex,'NONGFS')"
															id="nongfsamount{{vIndex}}" ng-model="objVoy.nongfsamount" /></td>
													</tr>
												</tbody>
													<tr>
								                    <th colspan=1 class="width_1 text-center"></th>
							                    	<th colspan=2 class="width_5 text-center">
									                <button	ng-click="addVoyageDet(trIndex,cIndex,vIndex, obj,'NONGFS')"
										            style="background-color: lawngreen; color: navy;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Add Voyage"><i class="fa fa-plus" aria-hidden="true"></i>Voyage</button>
								                    </th>
								                    <th colspan=2 class="width_5 text-center">
								                	<button ng-click="removeVoyageDet(trIndex,cIndex,vIndex, obj,'NONGFS')"
										            style="background-color: red; color: white;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Remove Voyage"><i class="fa fa-trash" aria-hidden="true"></i>Voyage</button>
								                    </th>
								                    <th colspan=4 class="width_8 text-center"></th>
												</tr>
											</table>
											<div style="display: flex;align-items: center;">
						                        
									                <button	ng-click="addVesselDet(trIndex,cIndex,row,'NONGFS')"
										            style="background-color: lawngreen; color: navy;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Add Vessel"><i class="fa fa-plus" aria-hidden="true"></i>Vessel</button>
								                    
								                	<button ng-click="removeVesselDet(trIndex,cIndex,row,'NONGFS',table)"
										            style="background-color: red; color: white;margin-left: 2%;" class="badge badge-info" type="button" data-toggle="tooltip"
										            title="Remove Vessel"><i class="fa fa-trash" aria-hidden="true"></i>Vessel</button>
										            
										            <label class="col-md-6 control-label" style="margin-left: 8%;"><b>Partner Wise Total Swap Value</b></label>
								                    
											</div>
											
											<div class="col-sm-3">
																										
															 <input type="text" ng-if="!objVoy.BlankVoyage" style="margin-left: 381%;margin-top: -24%;"
															class="form-control input-sm text-right"
															name="nongfsswapValueTot" id="nongfsswapValueTot{{vIndex}}" 
															ng-model="row.nongfsswapValueTot" /> <br>
															
											</div>
															<br>
															
										</div>
										<br>
										</div>
								
								<div class="col-sm-12 col-md-12 col-lg-12">
									<fieldset>
										<div class="form-group" style="margin-top: 1%;">
										<label class="col-md-1  control-label text-center"></label> 
										<label class="col-md-1  control-label text-center"></label> 
											<label class="col-md-1 control-label text-center" style="margin-left: 3%;"><b>Total Compensation</b></label>
											<label class="col-md-1  control-label text-center"><b>Total Teus</b></label> 
											<label class="col-md-1 control-label text-center"><b>Total Swap</b></label>
										<label class="col-md-1 control-label text-center"></label> 
										<label class="col-md-3  control-label text-center"></label> 
											<label class="col-md-1 control-label text-center" style="margin-left: -4%;"><b>Partners Compensation</b></label>
											<label class="col-md-1 control-label text-center"><b>Total Teus</b></label> 
											<label class="col-md-1 control-label text-center"><b>Total Swap</b></label>

										</div>

										<div class="form-group">
										<div class="col-md-1"></div>
										<div class="col-md-1"></div>
										<div class="col-md-1" style="margin-left: 3%;">
												<input type="text" class="form-control input-sm text-right"
													name="gfsTotComp" id="gfsTotComp"
													ng-model="objBean.gfsTotComp" ng-disabled="true" />
											</div>
											<div class="col-md-1">
												<input type="text" class="form-control input-sm text-right"
													name="gfsTotTeus" id="gfsTotTeus"
													ng-model="objBean.gfsTotTeus" ng-disabled="true" />
											</div>
											<div class="col-md-1">
												<input type="text" class="form-control input-sm text-right"
													name="gfsTotSwap" id="gfsTotSwap"
													ng-model="objBean.gfsTotSwap" ng-disabled="true" />
											</div>
											<div class="col-md-1"></div>
											<div class="col-md-3"></div>
											<div class="col-md-1" style="margin-left: -4%;">
														<input type="text"
															class="form-control input-sm text-right"
															name="nongfsTotComp" id="nongfsTotComp"
															ng-model="objBean.nongfsTotComp" ng-disabled="true" />
													</div>
											<div class="col-md-1" >
														<input type="text"
															class="form-control input-sm text-right"
															name="nongfsTotTeus" id="nongfsTotTeus"
															ng-model="objBean.nongfsTotTeus" ng-disabled="true" />
													</div>
													<div class="col-md-1">
														<input type="text"
															class="form-control input-sm text-right"
															name="nongfsTotSwap" id="nongfsTotSwap"
															ng-model="objBean.nongfsTotSwap" ng-disabled="true" />
													</div>
										</div>

										<div class="form-group">
											<label class="col-md-3 control-label" style="margin-left: 11.3%"><b>Difference</b></label>
											<div class="col-md-1">
												<input type="text" class="form-control input-sm text-right"
													name="totDiff" id="totDiff" ng-model="objBean.totDiff"
													ng-disabled="true" />
											</div>
											<button class="btn btn-success" type="button" ng-if="!objBean.newCycle && edit && objBean.amtDiffFlag" style="background-color: navy;color: darkorange!important;margin-left: 32%;"
									                ng-click="openDatePopup(trxIndex, objBean,objBean.gfsCycleFrom)"> <i class="fa fa-save"></i> JV Posting
								            </button>
								            <button class="btn btn-success" type="button" ng-if="edit && objBean.compamt" style="background-color: darkorange;color: darkblue!important;"
									                ng-click="openDateCompPopup(trxIndex, objBean,objBean.gfsCycleFrom)"> <i class="fa fa-save"></i> Compensation Posting
								            </button>
										</div>
											</fieldset>
										</div>
										</div>

							</form>

							<div class="col-sm-5 col-md-5 col-lg-5" ng-if="edit"
								style="border: border-radius: 2%; border: 1px solid #81a5af; width: 30%; width: fit-content;">
								<table class="table table-striped table-hover">
									<tr>
										<th colspan=2 class="width_5 text-center">Voyage</th>
										<th colspan=2 class="width_5 text-center">Vessel Capacity</th>
										<th colspan=2 class="width_5 text-center">MARSALINER Teus</th>
									</tr>
									<tbody ng-repeat="(aIndex, allocDet) in objBean.allocationDet">

										<tr>
											<td colspan=2 class="width_5 text-center">{{allocDet.voyage}}</td>

											<td colspan=2 class="width_5 text-center">{{allocDet.vesselCap}}</td>

											<td colspan=2 class="width_5 text-center">{{allocDet.allocteus}}</td>

										</tr>
									</tbody>
								</table>
								<br>
							</div>

						</div>
					</div>
				</div>
			</div>
			</accordion-group> </accordion>
		</div>
	</div>
	<div class="form-actions">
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
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</div>
<script type="text/ng-template" id="estimateacctposting">  
 <div class="wrapper-md">
  <div class="panel-body float-right padding-0">
    <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12 ">
     <fieldset>
      <legend>JV Date</legend>
      <div class="form-group">
             <label class="col-md-2 control-label line-height-30">JV Date<span style="color:red;">*</span></label>
             <div class="col-md-3">
                <div class="input-group input-append date" id="estimate_approve_Date">
                 <input type="text" class="form-control input-sm" name="approvedDt" id="approvedDt"
                 ng-model="poplist.jvDate" placeholder='dd/mm/yyyy' />
                 <span class="input-group-addon add-on">
                   <span class="glyphicon glyphicon-calendar"></span>
                 </span>
              </div>
             </div>
          </div>
     </fieldset>
    </div>
   </div>
   <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">        
          <div class="form-actions m-b-none">          
            <button class="btn btn-info" type="button" ng-click="confirm()">OK</button>
      <button class="btn btn-danger" ng-click="closePopup()">Cancel</button>           
          </div>
        </div>
       </div>
</div>
</div>
  </script>