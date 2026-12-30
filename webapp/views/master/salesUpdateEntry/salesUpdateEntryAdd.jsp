
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<<style>
textarea {
	width: 200px;resize:vertical;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="salessupportForm" class="form-horizontal" novalidate>
				<div class="row">

					
					<div class="col-sm-12 col-md-3 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Created Date</label>
								<div class="col-md-7">
									 <ng-bs3-datepicker data-ng-model="salessupportAdd.createdDate" 
										id="createdDate"  name="createdDate"    friendly-name="call Date"
										form-name="salessupportForm"  disabled="true"/> 
									<!--  <label class="col-md-1 control-label"
									           disabled="true">{{salessupportAdd.createdDate}}</label> -->
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
                                   <input type="text" class="form-control input-sm" autocomplete="off"
										data-ng-model="salessupportAdd.customer" 
										friendly-name="customer"  name="customer"
										typeahead-min-length='1'
										typeahead="r.text as r.text for r in customerDropList1 | filter:$viewValue | limitTo:10"
										id="customer"  />
								</div>
							</div>
							
							<div class="form-group" >
								<label class="col-md-5 control-label">Cap Code</label>
								<div class="col-md-7">
                                   <label class="col-md-5 control-label"
									           disabled="true">{{salessupportAdd.capCode}}</label>
								</div>
							</div>
							
							

							<div class="form-group">
								<label class="col-md-5 control-label">Contact Person</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="conctPerson" id="conctPerson" form-name="salessupportForm"
										ng-model="salessupportAdd.conctPerson" friendly-name="conct Person" />
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Contact E-Mail</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="conctMail" id="conctMail" form-name="salessupportForm"
										ng-model="salessupportAdd.conctMail" friendly-name="conct Mail" />
								</div>
							</div>
							

						<div class="form-group">
						  <label class="col-md-5 control-label">Customer Type</label>
							<div class="col-md-7">
							    <selectivity list="custTypeList"
										property="salessupportAdd.custType" id="custType"
										ng-model="salessupportAdd.custType" name="custType"
										friendly-name="custType" form-name="salessupportForm"></selectivity>
							</div>
						</div>
						
						<div class="form-group ">
								<label class="col-md-5 control-label ">Operation Type</label>
								<div class="col-md-7">
  										<select class="form-control" id="mlo_id" multiple="multiple" name="mlo_id"
															ng-model="salessupportAdd.operTypeArr" 
															friendly-name="operType "
															ng-options="p.text for p in operTypeList"
															 data-dropdownmultiselect>
															 <option data-ng-repeat="option in operTypeList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}" ></option>
							  </select> 
							  
							  
						<!-- 	 <select class="form-control" id="mlo_id" multiple="multiple" name="mlo_id"
															ng-model="salessupportAdd.mloShortNameArr" 
															friendly-name="Vessel Operator" 
															ng-options="p.text for p in mloShortNameList"
															 data-dropdownmultiselect>
															 <option data-ng-repeat="option in mloShortNameList"
													value="{{getOptionId(option)}}"
													ng-selected="isOptionSelected(option)"
													data-ng-bind-template="{{option.text}}"></option>
							  </select>  -->
 								</div>
	<br>
	<br>
	
							</div>				
							
							
							
							
							
							<div class="form-group">
						<label class="col-md-5 control-label">Visit Required</label>
							<div class="col-md-7">
					               <label class="i-checks checkbox-inline"> <input
										type="checkbox" name="visitReqd" ng-model="salessupportAdd.visitReqd" ng-click="visitreq()"> <i></i> 
									</label> 
								</div>
							</div>
									
						<div class="form-group">
								<label class="col-md-5 control-label">Follow Up Date</label>
								<div class="col-md-7">

									<ng-bs3-datepicker data-ng-model="salessupportAdd.followUpDate" 
										id="followUpDate"  name="followUpDate"    friendly-name="call Date"
										form-name="salessupportForm"  /> 
								</div>
							</div>			
									
									
									
						</fieldset>

					</div>
					
                    
                <div class="col-sm-12 col-md-3 col-lg-4">
				   <fieldset>

						<div class="form-group">
								<label class="col-md-5 control-label">Call Date
								 <span
									style="color: red;">*</span></label>
								<div class="col-md-7">

									<ng-bs3-datepicker data-ng-model="salessupportAdd.callDate" 
										id="callDate" 
										name="Call Date"    friendly-name="call Date"  validation="required"
										form-name="salessupportForm"  /> 
								</div>
							</div>
							
                           <div class="form-group">
								<label class="col-md-5 control-label">Existing / New</label>
								<div class="col-md-7">
									  <label class="col-md-1 control-label"
									           disabled="true">{{salessupportAdd.custExist}}</label>
								</div>
							</div>
                            
                            <div class="form-group" >
								<label class="col-md-5 control-label">Territory Code</label>
								<div class="col-md-7">
									 
									 <label class="col-md-7 control-label"
									           disabled="true">{{salessupportAdd.terrCode}}</label>
								</div>
							</div>
                            
                        <div class="form-group">
								<label class="col-md-5 control-label">Contact Phone</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="conctPhone" id="conctPhone" form-name="salessupportForm"
										ng-model="salessupportAdd.conctPhone" friendly-name="conct Phone" maxlength=10/>
								</div>
							</div>

                         <div class="form-group">
								<label class="col-md-5 control-label">Customer Area / Location</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="conctLoc" id="conctLoc" form-name="salessupportForm"
										ng-model="salessupportAdd.conctLoc" friendly-name="conct Loc" />
								</div>
							</div>

							 <div class="form-group">
								<label class="col-md-5 control-label">Commodity</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="commodity" id="commodity" form-name="salessupportForm"
										ng-model="salessupportAdd.commodity" friendly-name="commodity" />
								</div>
							</div>
							
							 <div class="form-group">
								<label class="col-md-5 control-label">Operating Ports</label>
								<div class="col-md-7">
									<input type="text" class="form-control input-sm"
										name="operPorts" id="operPorts" form-name="salessupportForm"
										ng-model="salessupportAdd.operPorts" friendly-name="operPorts" />
								</div>
							</div>
							
							
							<div class="form-group" ng-if="tentativeFlag">
								<label class="col-md-5 control-label">Tentative Visit Date</label>
								<div class="col-md-7">

									<ng-bs3-datepicker data-ng-model="salessupportAdd.tentVstDate" 
										id="tentVstDate"  name="tentVstDate"    friendly-name="call Date"
										form-name="salessupportForm"  /> 
								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">Remarks if any</label>
								<div class="col-md-7">
									<textarea type="text" class="form-control input-sm"
										name="remarks" id="remarks" form-name="salessupportForm"
										ng-model="salessupportAdd.remarks" friendly-name="remarks" />
								</div>
							</div>
							
							
							<div class="form-group" >
									<div class="col-md-5" style="margin-left:21%">
									<div class="radio radio-inline" >
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="salessupportAdd.isPotential"
											 value="yes" name="isPotential" 
											checked="checked"> <i></i>Potential
										</label>
									</div>
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="salessupportAdd.isPotential"
											 value="no" name="isPotential"
											checked="checked"> <i></i> Non Potential
										</label>
									</div>
									</div>
								</div> 
                         
						</fieldset>

					</div>
                    

				</div>
				

				
					
					<br>


				<div class="table-responsive" style="border: 1px solid #CCC;" ng-if="isEdit">
<table class="table table-striped table-hover dataTable no-footer"style="width: 100%">
	<thead class="dataTables-Main-Head"style="background-color: #e2e2e2;">		
						<tr>
							 <th colspan="4" rowspan="1" class="text-center"><h3>Follow Up Details</h3></th>
						</tr>		
						<tr>
							 <th colspan="1" rowspan="1" class="text-center width_2">Select</th>
							 <th colspan="1" rowspan="1" class="text-center width_10">Visit By</th>
							 <th colspan="1" rowspan="1" class="text-center width_10">Visit Date</th>
							 <th colspan="1" rowspan="1" class="text-center width_10">Remarks</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body" style="text-align:center">
						<tr ng-repeat="(trIndex,row) in  salessupportAdd.followUpDtls" data-ng-click="" >							
				    		<td class="width_2"><label class="i-checks m-b-none" ng-click="selectRow(trIndex)"> 
								<input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i>
								</label>
							</td>
				    		
							<td class="text-center  width_10">
							
								<selectivity list="employeeList"
									property="row.visitedBy" id="visitedBy{{trIndex}}"
									data-ng-model="row.visitedBy"
									name="visitedBy{{trIndex}}"
									friendly-name="{{ 'Row' + $index + 'visitedBy'}}"
									form-name="salessupportForm"></selectivity>
								
								
							</td>
							
							<td class="text-center width_10">
								
									<ng-bs3-datepicker data-ng-model="row.visitDate" 
									name="visitDate{{trIndex}}" friendly-name="{{ 'Row' + $index + '(visitDate)'}}"  validation="required"
									form-name="salessupportForm"  /> 
								
							</td>
							
							<td class="text-center width_10">
									<!-- <textarea type="text" class="form-control input-sm"
									name="remarks{{trIndex}}" form-name="salessupportForm" maxlength="55"
									ng-model="row.remarks" friendly-name="{{ 'Row' + $index + '(remarks)'}}" /> -->
									<textarea class="form-control input-sm fixed-textarea"
						              name="remarks{{trIndex}}"
						              form-name="salessupportForm"
						              cols="50"
						              ng-model="row.remarks"
						              friendly-name="{{ 'Row' + $index + '(remarks)'}}"></textarea>
								
							</td>
		
						</tr>
					</tbody>
				</table>
				
				<div class="text-left" id="AddOrRmvebtn" style="padding-left:15px;padding-top:15px;padding-bottom:15px;">
						<button ng-click="addCredRow()" class="btn btn-sm btn-info"
							tooltip="Add Row" ng-disabled="" type="button">
							<i class="fa fa-plus"></i>
						</button>
						
						<button ng-click="removeCredRow()" class="btn btn-sm btn-danger"
							type="button" tooltip="Delete">
							<i class="fa  fa-trash-o"></i>
						</button>
				</div>
			 </div> 



				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" type="button" ng-if="!isEdit"
								class="btn btn-success"
								ng-click="save(salessupportForm,salessupportAdd)">
								<i class="fa fa-save"></i> Save

							</button>
							<button class="btn btn-success" type="button" ng-if="isEdit"
								class="btn btn-success"
								ng-click="update(salessupportForm,salessupportAdd)">
								<i class="fa fa-save"></i> Update
							</button>
							

							<button class="btn btn-info" type="button"
								data-ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>
							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>




			</form>
		</div>
	</div>
</div>