<style>
 .ui-select-bootstrap .pull-left {
	float: left !important;
}
.ngdialog-content{
	width: 50% !important;
  	bottom: 160px !important;
  	margin: 0 auto !important;
} 
.multiselect{
width: 200px !important
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>


<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="jvtariffForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-md-4">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">JV Type</label>
								<div class="col-md-7">
									<selectivity list="jvPartnerList" property="jvtariff.jvpartner"
										id="jvpartner_id" ng-model="jvtariff.jvpartner"
										name="jvpartner_id" validation="required" 
										friendly-name="JV PARTNER" form-name="jvtariffForm"></selectivity>

								</div>
							</div>

							<div class="form-group" ng-if="edit && category">
								<label for="inputPassword" class="col-md-5 control-label">Cust
									Category</label>
								<div class="col-md-7 ">

									<selectivity list="custCateList" property="jvtariff.jvCategory"
										id="jvCategory_id" name="jvCategory_id"
										ng-model="jvtariff.jvCategory"
										friendly-name="Customer Category" validation="required"
										form-name="jvtariffForm"></selectivity>

								</div>
							</div>

							<div class="form-group " ng-if="!edit && category">
										<label class="col-md-5 control-label">Cust Category</label>
										<div class="col-md-7">

											<select id="txtCustomerCate" multiple="multiple"
												name="multiselect[]" ng-model="jvtariff.selectedCustomerCategory"
												ng-options="option.text for option in custCateList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in custCateList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.name}}"></option>
											</select>

										</div>
							</div>
							
							<div class="form-group" ng-if="edit && !category">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">

									<selectivity list="customerList" property="jvtariff.customer" 
										id="customer_id" ng-model="jvtariff.customer" name="customer_id" validation="required"
										friendly-name="CUSTOMER" form-name="jvtariffForm"></selectivity>




								</div>
							</div> 
							<div class="form-group " ng-if="!edit && !category">
										<label class="col-md-5 control-label">Customer</label>
										<div class="col-md-7">

											<select id="txtCustomer" multiple="multiple"
												name="multiselect[]" ng-model="jvtariff.selectedCustomer"
												ng-options="option.text for option in customerList"
												data-dropdownmultiselect>
												<option data-ng-repeat="option in customerList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.name}}"></option>
											</select>

										</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-md-4">
						<fieldset>

							<div class="form-group ">
								<label class="col-md-5 control-label">Date of Issue</label>
								<div class="col-md-7 ">
									<div class="input-group input-append date"
										id="dataOfIssuesDate">
										<input type="text" class="form-control input-sm"
											name="dataOfIssues" id="dataOfIssues"
											ng-model="jvtariff.dataOfIssues" placeholder='dd/mm/yyyy'
											friendly-name="Date of Issue" validation="required" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>



								</div>
							</div>

							<div class="form-group" ng-show="jvtariff.jvType == 'oneOff'">
								<label class="col-md-5 control-label">Vessel</label>
								<div class="col-md-7">

									<selectivity list="vesselList" property="jvtariff.vessel"
										id="vessel_id" ng-model="jvtariff.vessel" name="vessel_id"
										friendly-name="VESSEL" form-name="jvtariffForm"></selectivity>




								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-md-4">
						<fieldset>
							<div class="form-group ">
								<label for="inputPassword" class="col-md-5 control-label">Rate
									Type</label>
								<div class="col-md-7 ">

									<selectivity list="jvTypeList" property="jvtariff.jvType"
										id="jvType_id" name="jvType_id" ng-model="jvtariff.jvType"
										friendly-name="JV TYPE" validation="required"  
										form-name="jvtariffForm"></selectivity>

								</div>
							</div>

							<div class="form-group" ng-show="jvtariff.jvType == 'oneOff'">
								<label class="col-md-5 control-label">Voyage</label>
								<div class="col-md-7">

									<selectivity list="voyageList" property="jvtariff.voyage"
										id="voyage_id" ng-model="jvtariff.voyage" name="voyage_id"
										friendly-name="VOYAGE" form-name="jvtariffForm"></selectivity>
								</div>
							</div>


						</fieldset>
					</div>

				</div>
					<div class="row book-widget-row">
					<div class="col-sm-12 col-md-6 col-lg-6">
					
					<div class="form-group" >							
							<label class="col-md-3 control-label">File Upload </label>
								<div class="col-md-7">
								<div class="input-group">
								 <input type="file" class="form-control btn-primary" name="excelfile"
								  onchange="angular.element(this).scope().uploadFile(this)" />
								  
								  	<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="adduploadfiles()" data-toggle="tooltip" title="Add File">
											<i class="fa fa-plus"></i>
										</button>
									</span>
									</div>
								</div>
							</div>
					</div>
					<div class="col-sm-12 col-md-6 col-lg-6">
						<div class="" ng-repeat="(tIndex, filelist) in jvtariff.files">
								<a id="tbnewExport{{tIndex}}" style="display: none"
											href="{{filelist.filepath}}/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
											<div ng-if="filelist.quotation!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											</div>
											
											<div ng-if="filelist.quotation==''">
											{{tIndex+1}} ) <a style="color:green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
											ng-click="deleteuploadfiles(filelist.filename)" data-toggle="tooltip" title="Delete file">
											<i class="fa fa-trash"></i>
										</button>
											</div>
							
							</div>
					</div>
					</div>
				<div class="" ng-repeat="(tIndex, table) in jvtariff.charges">
					<table class="table table-striped b-t b-light">
						<tr>
							<th colspan=1 class="width_1 text-center"></th>

							<th colspan=1 class="width_10 text-center">SECTOR</th>
							<th colspan=1 class="width_10 text-center">SLOT</th>
							<th colspan=1 class="width_10 text-center">SUB SLOT</th>
							<th colspan=1 class="width_10 text-center">POL</th>
							<th colspan=1 class=" width_10 text-center">POD</th>
							<th colspan=1 class="width_10 text-center">VALID FROM</th>
							<th colspan=1 class="width_10 text-center">VALID TILL</th>
							<th colspan=1 class="width_10 text-center">Remarks</th>
							<th colspan=1 class="width_5 text-center">Is TBL</th>
							<th colspan=1 class="width_5 text-center">TBL SPECIAL</th>
							<th colspan=1 class="width_1"></th>
							<th colspan=1 class="width_1"></th>
						</tr>
						<tbody ng-repeat="(trIndex, row) in table.chargesDetails"
							ng-controller="tableCtrl">
							<tr>
								<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.select" id="section{{trIndex}}">
										<i></i>
								</label></td>
								
								

								<td>
								<select ng-model="row.sector" multiple="multiple"
              id="sector{{trIndex}}"  name="sector{{trIndex}}" ng-options="option.id as option.text for option in sectorList"
              >
         </select>
						 </td>
										<td> 
         
         <selectivity list="slotList" property="row.slot"
										id="slot{{trIndex}}" ng-model="row.slot"
										name="slot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SLOT)'}}"
										form-name="jvtariffForm"></selectivity>
       
         
         </td>
         
         	<td> 
         	  <selectivity list="subSlotList" property="row.subslot"
										id="subslot{{trIndex}}" ng-model="row.subslot"
										name="subslot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SLOTSUB)'}}"
										form-name="jvtariffForm"></selectivity>
		
      <!--    <selectivity list="subslotList" property="row.subslot"
										id="subslot{{trIndex}}" ng-model="row.subslot"
										name="subslot{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(SUBSLOT)'}}"
										form-name="jvtariffForm"></selectivity>
        -->
         
         </td>
								<td><selectivity list="portList" property="row.pol"
										id="pol{{trIndex}}" ng-model="row.pol" validation="required"
										name="pol{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POL)'}}"
										form-name="jvtariffForm"></selectivity></td>
								<td><selectivity list="portList" property="row.pod"
										id="pod{{trIndex}}" ng-model="row.pod" validation="required"
										name="pod{{trIndex}}"
										friendly-name="{{ 'Row' + ($index+1) + '(POD)'}}"
										form-name="jvtariffForm"></selectivity></td>

								<td>
									<div class="input-group input-append date"
										id="subValidfromDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidfrom" id="subValidfrom{{trIndex}}"
											ng-model="row.subValidFrom" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</td>
								<td>
									<div class="input-group input-append date"
										id="subValidToDate{{trIndex}}">
										<input type="text" class="form-control input-sm"
											name="subValidTo" id="subValidTo{{trIndex}}"
											ng-model="row.subValidTo" placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>

								</td>
								<td><textarea ng-model="row.remarks" id="remarks" rows="2"
										class="form-control"></textarea></td>
										
										<td><label class="i-checks m-b-none"> <input
										type="checkbox" ng-model="row.tbltariff" id="tbltariff{{trIndex}}" ng-click="checktbldata(row.tbltariff,row)">
										<i></i>
								</label></td>
								<td><selectivity list="tblspecialList" property="row.tblspecial"
										id="tblspecial{{trIndex}}" ng-model="row.tblspecial" 
										name="tblspecial{{trIndex}}"									 
										form-name="jvtariffForm" disabled="!row.tbldisable"></selectivity></td>
								<td>
									<button ng-click="doubleshowTable(trIndex,row)"
										class="btn btn-sm  btn-primary" type="button"
										tooltip="Charges">
										<i class="fa fa-bolt"></i>
									</button>
									
								</td>
								<td>
								   <button ng-click="copyJv(trIndex,row)" ng-if="trIndex!=0" class="btn btn-sm  btn-primary" type="button" data-toggle="tooltip" title="Copy">
          <i class="fa fa-copyright"></i>
         </button>
								</td>
							</tr>
							<tr>
								<td colspan="12">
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
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit" id="jvtariffsave"
											ng-click="submit(jvtariffForm)">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit" id="jvtariffsave"
											ng-click="submitupdate(jvtariffForm)">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Back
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
	 <div class="row">
	 	<div class="col-sm-12 col-md-12 col-lg-12">
	        <span class ="padding-left-10">
		 		<a class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> Algorithm </a>	         	
	        </span>
	       </div>
	 </div> 
</div>
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> JV Tariff Algorithm </div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title='JV Tariff Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/JV_Tariff_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script> 