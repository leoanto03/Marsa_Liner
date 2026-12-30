<style>
.table td {
	padding: 3px !important;
}


</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="disbursementAccountForm"
				novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group" ng-if="isEdit=='true'" ng-hide="true">
								<label clastds="col-md-4 control-label"> Disbursement Code
									<span style="color: red;">*</span>
								</label> <label class="col-md-1 control-label">{{disbursementAccount.disbursemnetCode}}</label>
							</div>
							
							<div class="form-group">
								<label class="col-md-4 control-label">Vessel <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5" ng-if="isEdit!='true'">
									<selectivity list="vesselList"
										property="additionalCharge.vesselCode" 
										ng-model="additionalCharge.vesselCode" id="vesselCode"
										name="vesselCode" object="tempDropDownObj"
										validation="required" friendly-name="Vessel"
										form-name="disbursementAccountForm"></selectivity>
									<!--   <select ng-model="disbursementAccount.vesselCode"
                                   id="vessel_id"
                                   name="berthId"
                                   allow-single-deselect="true"
                                   chosen
                                   search_contains="true"     ng-change="getVoyage1(r)"                              
                                   ng-options="r as r.text for r in vesselList" style="width: 200px;">
                                   </select> -->
								</div>
								
								<div class="col-md-5" ng-if="isEdit=='true'">
									<selectivity list="vesselList"
										property="additionalCharge.vesselCode" 
										ng-model="additionalCharge.vesselCode" id="vesselCode"
										name="vesselCode" object="tempDropDownObj"
										validation="required" friendly-name="Vessel" disabled="true"
										form-name="disbursementAccountForm"></selectivity>
									<!--   <select ng-model="disbursementAccount.vesselCode"
                                   id="vessel_id"
                                   name="berthId"
                                   allow-single-deselect="true"
                                   chosen
                                   search_contains="true"     ng-change="getVoyage1(r)"                              
                                   ng-options="r as r.text for r in vesselList" style="width: 200px;">
                                   </select> -->
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">Port <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5" ng-if="isEdit!='true'">
									<!--<input type="text" placeholder="Search Port" ng-model="disbursementAccount.portCode" name="portCode"
                                                        typeahead="c  as c.portCode for c in portList | filter:$viewValue | limitTo:10"  
                                                        class="form-control input-sm" required > -->
									<selectivity list="portList"
										property="additionalCharge.portCode"
										ng-model="additionalCharge.portCode" id="portCode"
										name="portCode" object="tempDropDownObj" validation="required"
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
								</div>
								
								<div class="col-md-5" ng-if="isEdit=='true'">
									<!--<input type="text" placeholder="Search Port" ng-model="disbursementAccount.portCode" name="portCode"
                                                        typeahead="c  as c.portCode for c in portList | filter:$viewValue | limitTo:10"  
                                                        class="form-control input-sm" required > -->
									<selectivity list="portList"
										property="additionalCharge.portCode"
										ng-model="additionalCharge.portCode" id="portCode" disabled="true"
										name="portCode" object="tempDropDownObj" validation="required"
										friendly-name="Port" form-name="disbursementAccountForm"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							
							 <div class="form-group">
								<label class="col-md-4 control-label">Voyage <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5" ng-if="isEdit!='true'">
									<!-- <input type="text" placeholder="Search Voyage" ng-model="disbursementAccount.voyageNo" name="voyageNo" 
                                          typeahead="c  as c.voyageNo for c in voyageList | filter:$viewValue | limitTo:10"  typeahead-on-select='getPort($item, $model, $label)'
                                          class="form-control input-sm" required >  --> 
									<selectivity list="voyageList"
										property="additionalCharge.voyageNo"
										ng-model="additionalCharge.voyageNo" id="voyageNo"
										name="voyageNo" validation="required" friendly-name="Voyage"
										form-name="disbursementAccountForm"></selectivity>
								</div>
								
								<div class="col-md-5" ng-if="isEdit=='true'">
									<!-- <input type="text" placeholder="Search Voyage" ng-model="disbursementAccount.voyageNo" name="voyageNo" 
                                          typeahead="c  as c.voyageNo for c in voyageList | filter:$viewValue | limitTo:10"  typeahead-on-select='getPort($item, $model, $label)'
                                          class="form-control input-sm" required >  --> 
									<selectivity list="voyageList"
										property="additionalCharge.voyageNo"
										ng-model="additionalCharge.voyageNo" id="voyageNo" disabled="true"
										name="voyageNo" validation="required" friendly-name="Voyage"
										form-name="disbursementAccountForm"></selectivity>
								</div>
							</div> 
							
							
							<div class="form-group">
								<label class="col-md-4 control-label">Cost Type <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5" ng-if="isEdit!='true'">
									<selectivity list="costTypeList"
										property="additionalCharge.costType" 
										ng-model="additionalCharge.costType" id="costType"
										name="costType" 
										validation="required" friendly-name="costType" 
										form-name="disbursementAccountForm"></selectivity>
									<!--   <select ng-model="disbursementAccount.vesselCode"
                                   id="vessel_id"
                                   name="berthId"
                                   allow-single-deselect="true"
                                   chosen
                                   search_contains="true"     ng-change="getVoyage1(r)"                              
                                   ng-options="r as r.text for r in vesselList" style="width: 200px;">
                                   </select> -->
								</div>
								
								<div class="col-md-5" ng-if="isEdit=='true'">
									<selectivity list="costTypeList"
										property="additionalCharge.costType"
										ng-model="additionalCharge.costType" id="costType" disabled="true"
										name="costType" 
										validation="required" friendly-name="costType"
										form-name="disbursementAccountForm"></selectivity>
									<!--   <select ng-model="disbursementAccount.vesselCode"
                                   id="vessel_id"
                                   name="berthId"
                                   allow-single-deselect="true"
                                   chosen
                                   search_contains="true"     ng-change="getVoyage1(r)"                              
                                   ng-options="r as r.text for r in vesselList" style="width: 200px;">
                                   </select> -->
								</div>
							</div>
							
						</fieldset>
					</div>
				</div>
				<br>
				<br>
				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
						 <tr>

								<th colspan=18 style="text-align:center;" >Load</th>
								

							</tr>
							<tr>
								<th class= "new-td-class">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Description&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
								<th class="width_5 text-center">Additional Charges(%)</th>
								<th class="width_5 text-center">M20</th>
								<th class="width_5 text-center">M40</th>
								<th class="width_5 text-center">M45</th>
								<th class="width_5 text-center">D20</th>
								<th class="width_5 text-center">D40</th>
								<th class="width_5 text-center">D45</th>
								<th class="width_5 text-center">R20</th>
								<th class="width_5 text-center">R40</th>
								<th class="width_5 text-center">OOG20</th>
								<th class="width_5 text-center">OOG40</th>
								<th class="width_5 text-center">IMCO20</th>
								<th class="width_5 text-center">IMCO40</th>
								<th class="width_5 text-center">FLEXI20</th>
								<th class="width_5 text-center">FLEXI40</th>
								<th class="width_5 text-center">DI20</th>
								<th class="width_5 text-center">DI40</th>
								
								<!-- <th class="width_5 text-center">OOG SLOT LOSS</th>
								<th class="width_5 text-center">TOTAL20</th>
								<th class="width_5 text-center">TOTAL40</th>
								<th class="width_5 text-center">Total Teus</th> -->
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex, row) in additionalChargeList">
							<tr>
								<td class= "new-td-class">
									
									{{row.description}}
									
									
								</td>
								<td>
									
										<input type="text" class="form-control input-sm" name="additionalCharge"
												style="text-align:right;" readonly="readonly" data-ng-model="row.additionalCharge" />
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="m20"
												 data-ng-model="row.m20" ng-change ="checkm20(trIndex,row.m20)" />
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="m40"
												 data-ng-model="row.m40" ng-change ="checkm40(trIndex,row.m40)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="m45"
												 data-ng-model="row.m45" ng-change ="checkm45(trIndex,row.m45)"/>
									
								</td>
								<td>
							
											<input type="text" class="form-control input-sm" name="d20"
												 data-ng-model="row.d20" ng-change ="checkd20(trIndex,row.d20)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="d40"
												 data-ng-model="row.d40" ng-change ="checkd40(trIndex,row.d40)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="d45"
												 data-ng-model="row.d45" ng-change ="checkd45(trIndex,row.d45)"/>
										
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="r20"
												 data-ng-model="row.r20" ng-change ="checkr20(trIndex,row.r20)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="r40"
												 data-ng-model="row.r40" ng-change ="checkr40(trIndex,row.r40)"/>
										
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="oog20"
												 data-ng-model="row.oog20" ng-change ="checkoog20(trIndex,row.oog20)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="oog40"
												 data-ng-model="row.oog40" ng-change ="checkoog40(trIndex,row.oog40)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="im20"
												 data-ng-model="row.imco20" ng-change ="checkimco20(trIndex,row.imco20)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="im40"
												 data-ng-model="row.imco40" ng-change ="checkimco40(trIndex,row.imco40)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm"
												name="flexi20" 
												data-ng-model="row.flexi20" ng-change ="checkflexi20(trIndex,row.flexi20)"/>
										
								</td>
								<td>
								
											<input type="text" class="form-control input-sm"
												name="flexi40" 
												data-ng-model="row.flexi40" ng-change ="checkflexi40(trIndex,row.flexi40)"/>
										
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="ri20"
												 data-ng-model="row.di20" ng-change ="checkdi20(trIndex,row.di20)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="ri40"
												 data-ng-model="row.di40" ng-change ="checkdi40(trIndex,row.di40)"/>
										
								</td>
								
							</tr>
						</tbody>
					</table>
				</div>
				

					<br>
					<br>

				<div class="table-responsive">
					<table class="table table-striped b-t b-light">
						<thead>
							<tr>

								<th colspan=18 style="text-align:center;">Discharge</th>
								

							</tr>
							<tr>
								<th class= "new-td-class">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Description&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</th>
								<th class="width_5 text-center">Additional Charges(%)</th>
								<th class="width_5 text-center">M20</th>
								<th class="width_5 text-center">M40</th>
								<th class="width_5 text-center">M45</th>
								<th class="width_5 text-center">D20</th>
								<th class="width_5 text-center">D40</th>
								<th class="width_5 text-center">D45</th>
								<th class="width_5 text-center">R20</th>
								<th class="width_5 text-center">R40</th>
								<th class="width_5 text-center">OOG20</th>
								<th class="width_5 text-center">OOG40</th>
								<th class="width_5 text-center">IMCO20</th>
								<th class="width_5 text-center">IMCO40</th>
								<th class="width_5 text-center">FLEXI20</th>
								<th class="width_5 text-center">FLEXI40</th>
								<th class="width_5 text-center">DI20</th>
								<th class="width_5 text-center">DI40</th>
								
								<!-- <th class="width_5 text-center">OOG SLOT LOSS</th>
								<th class="width_5 text-center">TOTAL20</th>
								<th class="width_5 text-center">TOTAL40</th>
								<th class="width_5 text-center">Total Teus</th> -->
							</tr>
						</thead>
						<tbody ng-repeat="(trIndex1, row1) in additionalChargeList1">
							<tr>
								<td class= "new-td-class">
									
									{{row1.description}}
									
									
								</td>
								<td>
									
										<input type="text" class="form-control input-sm" name="additionalCharge"
												style="text-align:right;" readonly="readonly" data-ng-model="row1.additionalCharge" />
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="m20"
												 data-ng-model="row1.m20D" ng-change ="checkm20D(trIndex1,row1.m20D)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="m40"
												 data-ng-model="row1.m40D" ng-change ="checkm40D(trIndex1,row1.m40D)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="m45"
												 data-ng-model="row1.m45D" ng-change ="checkm45D(trIndex1,row1.m45D)"/>
									
								</td>
								<td>
							
											<input type="text" class="form-control input-sm" name="d20"
												 data-ng-model="row1.d20D" ng-change ="checkd20D(trIndex1,row1.d20D)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="d40"
												 data-ng-model="row1.d40D" ng-change ="checkd40D(trIndex1,row1.d40D)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="d45"
												 data-ng-model="row1.d45D" ng-change ="checkd45D(trIndex1,row1.d45D)"/>
										
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="r20"
												 data-ng-model="row1.r20D" ng-change ="checkr20D(trIndex1,row1.r20D)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="r40"
												 data-ng-model="row1.r40D" ng-change ="checkr40D(trIndex1,row1.r40D)"/>
										
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="oog20"
												 data-ng-model="row1.oog20D" ng-change ="checkoog20D(trIndex1,row1.oog20D)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="oog40"
												 data-ng-model="row1.oog40D" ng-change ="checkoog40D(trIndex1,row1.oog40D)"/>
									
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="im20"
												 data-ng-model="row1.imco20D" ng-change ="checkimco20D(trIndex1,row1.imco20D)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="im40"
												 data-ng-model="row1.imco40D" ng-change ="checkimco40D(trIndex1,row1.imco40D)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm"
												name="flexi20" 
												data-ng-model="row1.flexi20D" ng-change ="checkflexi20D(trIndex1,row1.flexi20D)"/>
										
								</td>
								<td>
								
											<input type="text" class="form-control input-sm"
												name="flexi40" 
												data-ng-model="row1.flexi40D" ng-change ="checkflexi40D(trIndex1,row1.flexi40D)"/>
										
								</td>
								<td>
									
											<input type="text" class="form-control input-sm" name="ri20"
												 data-ng-model="row1.di20D" ng-change ="checkdi20D(trIndex1,row1.di20D)"/>
									
								</td>
								<td>
								
											<input type="text" class="form-control input-sm" name="ri40"
												 data-ng-model="row1.di40D" ng-change ="checkdi40D(trIndex1,row1.di40D)"/>
										
								</td>
								
							</tr>
						</tbody>
					</table>
				</div>



				<br>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" id="savebt" ng-model="savebt"
								type="button"
								ng-click="save(additionalChargeList)"
								ng-if="isEdit!='true'">
								<i class="fa fa-save"></i> Save
							</button>

							<!-- <button class="btn btn-success" id="final" ng-model="final"
								type="button"
								ng-click="submitFinal(disbursementAccountForm,disbursementAccount)">
								Submit</button> -->


							<button class="btn btn-info" type="button" ng-if="isEdit!='true'"
								ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-success" id="updatebt" type="button"
								ng-if="isEdit=='true'"
								ng-click="submit(additionalChargeList)">
								<i class="fa fa-save"></i> Update
							</button>


							<button class="btn btn-danger" type="reset" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

<script type="text/ng-template" id="chargesInfo">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th></th>
        <th align="right">Containers Count</th>
        <th align="right">RATE PER BOX / TUES</th>
		<th align="right">TOTAL</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_import20}}</td> 
		<td align="right">{{charges.mty_imports_rate}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
		<td>40'</td>
		<td align="right">{{charges.mty_import40}}</td>
		<td align="right">{{charges.mty_imports_rate40}}</td>
		<td align="right">{{charges.total_mty_import40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>EMPTY EXPORT</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>20'</td>
		<td align="right">{{charges.mty_export20}}</td>
		<td align="right">{{charges.mty_exports_rate}}</td>
		<td align="right">{{charges.total_mty_export20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>40'</td>
		<td align="right">{{charges.mty_export40}}</td>
		<td align="right">{{charges.mty_exports_rate40}}</td>
		<td align="right">{{charges.total_mty_export40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>LADEN IMPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>20'</td>
		<td align="right">{{charges.laden_import20}}</td>
		<td align="right">{{charges.laden_imports_rate}}</td>
		<td align="right">{{charges.total_laden_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" >
        <td>40'</td>
		<td align="right">{{charges.laden_import40}}</td>
		<td align="right">{{charges.laden_imports_rate40}}</td>
		<td align="right">{{charges.total_laden_import40}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port != 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>LADEN EXPORT</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>20'</td>
		<td align="right">{{charges.laden_exports20}}</td>
		<td align="right">{{charges.laden_exports_rate20}}</td>
		<td align="right">{{charges.total_laden_exports20}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList" ng-if="port == 'CN'">
        <td>40'</td>
		<td align="right">{{charges.laden_exports40}}</td>
		<td align="right">{{charges.laden_exports_rate40}}</td>
		<td align="right">{{charges.total_laden_exports40}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="boxcommission"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  <script type="text/ng-template" id="fileGenModal">
<div class="modal-header" style="background-color:#F9F9F9;"> <b>MSA Details</b> </div>
<div class="row">
<div class="col-lg-12">
<div class="col-lg-12" style="background-color:#FFFFFF;">
<label class="Control-label"><br>Last Submitted MSA for the Agent is : {{supplierstat.monthYear}}<br><label>
</div>
</div> 
</div>
<div class="modal-footer" style="background-color:#F9F9F9;">
<div style="margin-right:34%">

</div>
</div>
</script>

<script type="text/ng-template" id="slotCostDtl">

<div class="modal-header bold"> Slot Cost Details </div>
<div class="row">
 <div class="col-lg-12">
  <div class="col-lg-12">  
  <div class="table-responsive tr-fixed">
<div ng-if="slotCostDtlList.length == 0 || slotCostDtlObj.totalCost==0">

<span style="color:red;" class="bold">Slot cost details not found!. </span>

</div>
   <table border=1 cellspacing=0 cellpadding=0
              bordercolor="#808080"
              class="table table-striped table-hover dataTable no-footer booksfixed">
       <thead class="tr-thead dataTables-Main-Head" ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">

        <tr>
<th class="width_6">Quotation No.</th>
<th class="width_6">Customer</th>
<th class="width_6">Slot</th>
<th class="width_6" ng-if="slotCostDtlObj.m20>0">M20</th>
<th class="width_6" ng-if="slotCostDtlObj.m40>0">M40</th>
<th class="width_6" ng-if="slotCostDtlObj.m45>0">M45</th>
<th class="width_6" ng-if="slotCostDtlObj.d20>0">D20</th>
<th class="width_6" ng-if="slotCostDtlObj.d40>0">D40</th>
<th class="width_6" ng-if="slotCostDtlObj.d45>0">D45</th>
<th class="width_6" ng-if="slotCostDtlObj.r20>0">R20</th>
<th class="width_6" ng-if="slotCostDtlObj.r40>0">R40</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20>0">OOG20</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40>0">OOG40</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20>0">RI20</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40>0">RI40</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi20>0">FLEXI_20</th>
<th class="width_6" ng-if="slotCostDtlObj.flexi40>0">FLEXI_40</th>
<th class="width_6" ng-if="slotCostDtlObj.im20>0">IMCO_20</th>
<th class="width_6" ng-if="slotCostDtlObj.im40>0">IMCO_40</th>
<th class="width_6" ng-if="slotCostDtlObj.oogSlotLoss>0">OOG Slot Loss</th>

<th class="width_6" ng-if="slotCostDtlObj.m20Rate>0">M20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m40Rate>0">M40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.m45Rate>0">M45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d20Rate>0">D20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d40Rate>0">D40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.d45Rate>0">D45 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r20Rate>0">R20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.r40Rate>0">R40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog20Rate>0">OOG20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.oog40Rate>0">OOG40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI20Rate>0">RI20 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rI40Rate>0">RI40 Rate</th>
<th class="width_6" ng-if="slotCostDtlObj.rev>0">Cost</th>
<th class="width_6" ng-if="slotCostDtlObj.rebate>0">Rebate</th>
<th class="width_6" ng-if="slotCostDtlObj.totalCost>0">Cost-Rebate</th>
           </tr>
       </thead>
      
       <tbody class="tr-tbody" >
        <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack=='VERESK' " style="background-color:#98fb98 !important">
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>

     <tr ng-repeat="slotCostDtl in slotCostDtlList" ng-init="$rowIndex = $index" ng-if="slotCostDtlList.length > 0  &&  slotCostDtl.stack!='VERESK' " >
 <td class="width_6 padding-text-align text-left "  >
            <span>{{slotCostDtl.pqNo}}</span>            
         </td>
         <td class="width_6 padding-text-align text-left " >
            <span>{{slotCostDtl.mloName}}</span>            
         </td>
  			<td class="width_6 padding-text-align text-center " >
            <span>{{slotCostDtl.slotName}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0 ">
            <span>{{slotCostDtl.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span>{{slotCostDtl.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span>{{slotCostDtl.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span>{{slotCostDtl.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span>{{slotCostDtl.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span>{{slotCostDtl.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span>{{slotCostDtl.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span>{{slotCostDtl.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span>{{slotCostDtl.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span>{{slotCostDtl.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span>{{slotCostDtl.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span>{{slotCostDtl.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span>{{slotCostDtl.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span>{{slotCostDtl.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span>{{slotCostDtl.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span>{{slotCostDtl.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span>{{slotCostDtl.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span>{{slotCostDtl.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span>{{slotCostDtl.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span>{{slotCostDtl.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span>{{slotCostDtl.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span>{{slotCostDtl.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span>{{slotCostDtl.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span>{{slotCostDtl.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span>{{slotCostDtl.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span>{{slotCostDtl.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span>{{slotCostDtl.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span>{{slotCostDtl.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span>{{slotCostDtl.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtl.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtl.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span>{{slotCostDtl.totalCost}}</span>            
         </td>
        </tr>
      

<tr ng-if="slotCostDtlList.length > 0 && slotCostDtlObj.totalCost>0">
         <td class="width_6 padding-text-align text-left " colspan="3" >          
            <span class="bold">Total</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20>0">
            <span class="bold">{{slotCostDtlObj.m20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40>0">
            <span class="bold">{{slotCostDtlObj.m40}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45>0">
            <span class="bold">{{slotCostDtlObj.m45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20>0">
            <span class="bold">{{slotCostDtlObj.d20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40>0">
            <span class="bold">{{slotCostDtlObj.d40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45>0" >
            <span class="bold">{{slotCostDtlObj.d45}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20>0" >
            <span class="bold">{{slotCostDtlObj.r20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.r40>0">
            <span class="bold">{{slotCostDtlObj.r40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20>0">
            <span class="bold">{{slotCostDtlObj.oog20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.oog40>0">
            <span class="bold">{{slotCostDtlObj.oog40}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20>0">
            <span class="bold">{{slotCostDtlObj.rI20}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right "  ng-if="slotCostDtlObj.rI40>0">
            <span class="bold">{{slotCostDtlObj.rI40}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi20>0" >
            <span class="bold">{{slotCostDtlObj.flexi20}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.flexi40>0">
            <span class="bold">{{slotCostDtlObj.flexi40}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im20>0">
            <span class="bold">{{slotCostDtlObj.im20}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.im40>0">
            <span class="bold">{{slotCostDtlObj.im40}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oogSlotLoss>0">
            <span class="bold">{{slotCostDtlObj.oogSlotLoss}}</span>            
         </td>
  		

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m20Rate>0">
            <span class="bold">{{slotCostDtlObj.m20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m40Rate>0">
            <span class="bold">{{slotCostDtlObj.m40Rate}}</span>            
         </td>
  		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.m45Rate>0">
            <span class="bold">{{slotCostDtlObj.m45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d20Rate>0">
            <span class="bold">{{slotCostDtlObj.d20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d40Rate>0">
            <span class="bold">{{slotCostDtlObj.d40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.d45Rate>0">
            <span class="bold">{{slotCostDtlObj.d45Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r20Rate>0">
            <span class="bold">{{slotCostDtlObj.r20Rate}}</span>            
         </td>
        <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.r40Rate>0">
            <span class="bold">{{slotCostDtlObj.r40Rate}}</span>            
         </td>
  			<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog20Rate>0">
            <span class="bold">{{slotCostDtlObj.oog20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.oog40Rate>0">
            <span class="bold">{{slotCostDtlObj.oog40Rate}}</span>            
         </td>

		<td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI20Rate>0">
            <span class="bold">{{slotCostDtlObj.rI20Rate}}</span>            
         </td>
  		 <td class="width_6 padding-number-align text-right " ng-if="slotCostDtlObj.rI40Rate>0">
            <span class="bold">{{slotCostDtlObj.rI40Rate}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.rev>0">
            <span class="bold">{{slotCostDtlObj.rev}}</span>            
         </td>
<td class="width_6 padding-number-align-right text-right "  ng-if="slotCostDtlObj.rebate>0">
            <span class="bold">{{slotCostDtlObj.rebate}}</span>            
         </td>
  			<td class="width_6 padding-number-align-right text-right " ng-if="slotCostDtlObj.totalCost>0">
            <span class="bold">{{slotCostDtlObj.totalCost}}</span>            
         </td>
	
        </tr>
       </tbody>
 
    </table>
<br>
 <span style="width: 15px; height: 15px; float: left; background-color:#98fb98 !important"></span><span>
           * VERESK LOADING.</span>
<br>
   </div> 
  </div>
 </div> 
</div>
<div class="modal-footer">

 
 <button class="btn btn-danger" type="button" ng-click="closeDialog()">Cancel</button>
</div>
 </script>
 
 <script type="text/ng-template" id="thcCost">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
		<tr ng-if="port == 'PSA'">
		<th></th>
        <th class="text-center" colspan="3">Regular</th>
		<th class="text-center" colspan="3">Transhipment</th>
		<th></th>
		<th></th>
       </tr>
       <tr>
        <th>Container Type</th>
        <th>Cost</th>
        <th>Export</th>
		<th>Import</th>
		<th ng-if="port == 'PSA'">Cost</th>
        <th ng-if="port == 'PSA'">Export</th>
		<th ng-if="port == 'PSA'">Import</th>
		<th>Total No of Containers</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20E}}</td>
		<td align="right">{{charges.m20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m20Its}}</td>

		<td align="right">{{charges.m20T}}</td>
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40E}}</td>
		<td align="right">{{charges.m40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m40Its}}</td>

		<td align="right">{{charges.m40T}}</td>
		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45E}}</td>
		<td align="right">{{charges.m45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.m45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.m45Its}}</td>

		<td align="right">{{charges.m45T}}</td>
		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20E}}</td>
		<td align="right">{{charges.d20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d20Its}}</td>

		<td align="right">{{charges.d20T}}</td>
		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40E}}</td>
		<td align="right">{{charges.d40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d40Its}}</td>

		<td align="right">{{charges.d40T}}</td>
		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45E}}</td>
		<td align="right">{{charges.d45I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.d45Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.d45Its}}</td>

		<td align="right">{{charges.d45T}}</td>
		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20E}}</td>
		<td align="right">{{charges.r20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r20Its}}</td>

		<td align="right">{{charges.r20T}}</td>
		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40E}}</td>
		<td align="right">{{charges.r40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.r40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.r40Its}}</td>

		<td align="right">{{charges.r40T}}</td>
		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20E}}</td>
		<td align="right">{{charges.oog20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog20Its}}</td>

		<td align="right">{{charges.oog20T}}</td>
		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40E}}</td>
		<td align="right">{{charges.oog40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oog40Its}}</td>

		<td align="right">{{charges.oog40T}}</td>
		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>RI20</td>
		<td align="right">{{charges.ri20C}}</td>
		<td align="right">{{charges.ri20E}}</td>
		<td align="right">{{charges.ri20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri20Its}}</td>

		<td align="right">{{charges.ri20T}}</td>
		<td align="right">{{charges.ri20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>RI40</td>
		<td align="right">{{charges.ri40C}}</td>
		<td align="right">{{charges.ri40E}}</td>
		<td align="right">{{charges.ri40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.ri40Its}}</td>

		<td align="right">{{charges.ri40T}}</td>
		<td align="right">{{charges.ri40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MH40</td>
		<td align="right">{{charges.mh40C}}</td>
		<td align="right">{{charges.mh40E}}</td>
		<td align="right">{{charges.mh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mh40Its}}</td>

		<td align="right">{{charges.mh40T}}</td>
		<td align="right">{{charges.mh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>DH40</td>
		<td align="right">{{charges.dh40C}}</td>
		<td align="right">{{charges.dh40E}}</td>
		<td align="right">{{charges.dh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.dh40Its}}</td>

		<td align="right">{{charges.dh40T}}</td>
		<td align="right">{{charges.dh40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>RH40</td>
		<td align="right">{{charges.rh40C}}</td>
		<td align="right">{{charges.rh40E}}</td>
		<td align="right">{{charges.rh40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.rh40Its}}</td>

		<td align="right">{{charges.rh40T}}</td>
		<td align="right">{{charges.rh40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.di20E}}</td>
		<td align="right">{{charges.di20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di20Its}}</td>

		<td align="right">{{charges.di20T}}</td>
		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.di40E}}</td>
		<td align="right">{{charges.di40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.di40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.di40Its}}</td>

		<td align="right">{{charges.di40T}}</td>
		<td align="right">{{charges.di40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>IMCO 5.1 / 5.2 20</td>
		<td align="right">{{charges.imco20C}}</td>
		<td align="right">{{charges.imco20E}}</td>
		<td align="right">{{charges.imco20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco20Its}}</td>

		<td align="right">{{charges.imco20T}}</td>
		<td align="right">{{charges.imco20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>IMCO 5.1 / 5.2 40</td>
		<td align="right">{{charges.imco40C}}</td>
		<td align="right">{{charges.imco40E}}</td>
		<td align="right">{{charges.imco40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.imco40Its}}</td>

		<td align="right">{{charges.imco40T}}</td>
		<td align="right">{{charges.imco40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MI20</td>
		<td align="right">{{charges.mi20C}}</td>
		<td align="right">{{charges.mi20E}}</td>
		<td align="right">{{charges.mi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi20Its}}</td>

		<td align="right">{{charges.mi20T}}</td>
		<td align="right">{{charges.mi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MI40</td>
		<td align="right">{{charges.mi40C}}</td>
		<td align="right">{{charges.mi40E}}</td>
		<td align="right">{{charges.mi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.mi40Its}}</td>

		<td align="right">{{charges.mi40T}}</td>
		<td align="right">{{charges.mi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOGI20</td>
		<td align="right">{{charges.oogi20C}}</td>
		<td align="right">{{charges.oogi20E}}</td>
		<td align="right">{{charges.oogi20I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi20Its}}</td>

		<td align="right">{{charges.oogi20T}}</td>
		<td align="right">{{charges.oogi20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>OOGI40</td>
		<td align="right">{{charges.oogi40C}}</td>
		<td align="right">{{charges.oogi40E}}</td>
		<td align="right">{{charges.oogi40I}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Cts}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Ets}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.oogi40Its}}</td>

		<td align="right">{{charges.oogi40T}}</td>
		<td align="right">{{charges.oogi40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>General Mertic</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.generalMertic}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>STEVEDORE</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>

		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.stevedore}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td>MUNTAJAT CARGO</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.total_mty_import20}}</td>
		
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>
		<td align="right" ng-if="port == 'PSA'">{{charges.total_mty_import20}}</td>

		<td align="right">{{charges.total_mty_import20}}</td>
		<td align="right">{{charges.muntajatCargoA}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="tsThc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Charges Info </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Container Type</th>
        <th>Quantity</th>
		<th>Rate</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesOprList">
        <td>{{charges.remarks}}</td>
		<td>{{charges.qty}}</td>
		<td>{{charges.rate}}</td>
		<td>{{charges.estBcAmountTotal}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm" ng-model="estTotal" disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="agencyCrc">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Break up </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
		<tr>
        <th></th>
        <th class="text-center" colspan="2">Load</th>
        <th class="text-center" colspan="2">Discharge</th>
		<th></th>
       </tr>
       <tr>
        <th class="text-center">Container Type</th>
        <th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Count</th>
        <th class="text-center">Rate</th>
		<th class="text-center">Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M20</td>
		<td align="right">{{charges.m20C}}</td>
		<td align="right">{{charges.m20R}}</td>	

		<td align="right">{{charges.m20CD}}</td>
		<td align="right">{{charges.m20RD}}</td>	
	
		<td align="right">{{charges.m20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M40</td>
		<td align="right">{{charges.m40C}}</td>
		<td align="right">{{charges.m40R}}</td>

		<td align="right">{{charges.m40CD}}</td>
		<td align="right">{{charges.m40RD}}</td>

		<td align="right">{{charges.m40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">M45</td>
		<td align="right">{{charges.m45C}}</td>
		<td align="right">{{charges.m45R}}</td>

		<td align="right">{{charges.m45CD}}</td>
		<td align="right">{{charges.m45RD}}</td>

		<td align="right">{{charges.m45A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D20</td>
		<td align="right">{{charges.d20C}}</td>
		<td align="right">{{charges.d20R}}</td>

		<td align="right">{{charges.d20CD}}</td>
		<td align="right">{{charges.d20RD}}</td>

		<td align="right">{{charges.d20A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D40</td>
		<td align="right">{{charges.d40C}}</td>
		<td align="right">{{charges.d40R}}</td>

		<td align="right">{{charges.d40CD}}</td>
		<td align="right">{{charges.d40RD}}</td>

		<td align="right">{{charges.d40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">D45</td>
		<td align="right">{{charges.d45C}}</td>
		<td align="right">{{charges.d45R}}</td>

		<td align="right">{{charges.d45CD}}</td>
		<td align="right">{{charges.d45RD}}</td>

		<td align="right">{{charges.d45A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R20</td>
		<td align="right">{{charges.r20C}}</td>
		<td align="right">{{charges.r20R}}</td>

		<td align="right">{{charges.r20CD}}</td>
		<td align="right">{{charges.r20RD}}</td>

		<td align="right">{{charges.r20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">R40</td>
		<td align="right">{{charges.r40C}}</td>
		<td align="right">{{charges.r40R}}</td>

		<td align="right">{{charges.r40CD}}</td>
		<td align="right">{{charges.r40RD}}</td>

		<td align="right">{{charges.r40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG20</td>
		<td align="right">{{charges.oog20C}}</td>
		<td align="right">{{charges.oog20R}}</td>

		<td align="right">{{charges.oog20CD}}</td>
		<td align="right">{{charges.oog20RD}}</td>

		<td align="right">{{charges.oog20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">OOG40</td>
		<td align="right">{{charges.oog40C}}</td>
		<td align="right">{{charges.oog40R}}</td>

		<td align="right">{{charges.oog40CD}}</td>
		<td align="right">{{charges.oog40RD}}</td>

		<td align="right">{{charges.oog40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 20</td>
		<td align="right">{{charges.imco_20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.imco_20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.imco_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">IMCO 40</td>
		<td align="right">{{charges.imco_40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.imco_40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.imco_40A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 20</td>
		<td align="right">{{charges.flexi_20C}}</td>
		<td align="right">{{charges.flexi_20R}}</td>

		<td align="right">{{charges.flexi_20CD}}</td>
		<td align="right">{{charges.flexi_20RD}}</td>

		<td align="right">{{charges.flexi_20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">FLEXI 40</td>
		<td align="right">{{charges.flexi_40C}}</td>
		<td align="right">{{charges.flexi_40R}}</td>

		<td align="right">{{charges.flexi_40CD}}</td>
		<td align="right">{{charges.flexi_40RD}}</td>

		<td align="right">{{charges.flexi_40A}}</td>
       </tr>
 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI20</td>
		<td align="right">{{charges.di20C}}</td>
		<td align="right">{{charges.imco_20R}}</td>

		<td align="right">{{charges.di20CD}}</td>
		<td align="right">{{charges.imco_20RD}}</td>

		<td align="right">{{charges.di20A}}</td>
       </tr>
<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in  chargesOprList">
        <td align="center">DI40</td>
		<td align="right">{{charges.di40C}}</td>
		<td align="right">{{charges.imco_40R}}</td>

		<td align="right">{{charges.di40CD}}</td>
		<td align="right">{{charges.imco_40RD}}</td>

		<td align="right">{{charges.di40A}}</td>
       </tr>

      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" align="right" class="form-control input-sm text-right" ng-model="total"  disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>
  
  <script type="text/ng-template" id="portCost">  
 
<div class="wrapper-md">
  <div class="panel-body padding-0">
    <div class="row">
	<legend> Port Cost Details </legend>
    <div class="col-sm-12 col-md-12 col-lg-12 ">
		<table class="table table-striped table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th>Container No</th>
        <th>Container Type</th>
        <th>Load/Discharge</th>
		<th>Amount</th>
       </tr>
      </thead>
      <tbody class="dataTables-Main-Body">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="charges in chargesList">
        <td>{{charges.containerNo}}</td>
		<td>{{charges.containerType}}</td>
		<td>{{charges.load_Discharge}}</td>
		<td>{{charges.estBcAmountTotal}}</td>
       </tr>
      </tbody>
     </table>   
    </div>
	<div class="col-sm-12 col-md-4 col-lg-4 col-md-offset-8 col-lg-offset-8 padding-top-10">
		<label class="col-md-5 text-right padding-top-5"><b>Total</b></label>
		<div class="col-md-7 padding-left-0">
			<input type="text" class="form-control input-sm" ng-model="estTotal" disabled>
		</div>
	</div>
	<div class="col-sm-12 col-md-12 col-lg-12">        
        <div class="form-actions m-b-none">          
      		<button class="btn btn-danger" ng-click="closeDialog()">Cancel</button>           
         </div>
    </div>
   </div>

  </div>
 </div>
  </script>