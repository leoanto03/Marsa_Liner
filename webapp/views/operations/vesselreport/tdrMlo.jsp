<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default panel-default-form"></div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" novalidate>
				<div class="row book-widget-row">

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VESSEL</label>
								<div class="col-md-6">
									<selectivity list="vesselList" property="tdrmlo.vessel" id="vessel"></selectivity>
							  <span class="input-group-btn ">
							           <button class="btn btn-info input-sm" type="button" ng-click="clearData('VESSEL')" style="margin-top:-30px;margin-left: 172px;">
							            <i class="fa fa-times"></i>
							           </button>
							          </span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-6 inputGroupContainer">
									<select id="port_id" multiple="multiple" name="pod"
										ng-model="tdrmlo.lpod"
										ng-options="option.text for option in podList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in podList"
											value="{{getPodOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>
								</div>
							</div>
						
						</fieldset>
					</div>
					
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">VOYAGE</label>
								<div class="col-md-6">
									<selectivity list="voyageList" property="tdrmlo.voyage"	id="voyage"></selectivity>
									<span class="input-group-btn ">
							           <button class="btn btn-info input-sm" type="button" ng-click="clearData('VOYAGE')" style="margin-top:-30px;margin-left: 172px;">
							            <i class="fa fa-times"></i>
							           </button>
							          </span>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD ISO CODE</label>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="portIsoList" property="tdrmlo.portisocode" id="portisocode"   ></selectivity>
									<span class="input-group-btn ">
							           <button class="btn btn-info input-sm" type="button" ng-click="clearData('POD ISO CODE')" style="margin-top:-30px;margin-left: 172px;">
							            <i class="fa fa-times"></i>
							           </button>
							          </span>
								</div>
							</div>
 
						</fieldset>
					</div>
					
						<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
								

							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-6 inputGroupContainer">
									<selectivity list="polList" property="tdrmlo.pol"
										id="txtpol"></selectivity>
									<span class="input-group-btn ">
										<button class="btn btn-info input-sm" type="button"
											ng-click="clearData('POL')"
											style="margin-top: -30px; margin-left: 172px;">
											<i class="fa fa-times"></i>
										</button>
									</span> 

								</div>
							</div>
							
							<div class="form-group">
								<label class="col-md-5 control-label">SUB SLOT</label>
								<div class="col-md-6 inputGroupContainer">

									<select id="txtSubSLot" multiple="multiple" name="subSlot"
										ng-model="tdrmlo.subSlot"
										ng-options="option.text for option in subSlotList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in subSlotList"
											value="{{getslotOptionId(option)}}"
											ng-selected="isVesselOptionSelected(option)"
											data-ng-bind-template="{{option.text}}"></option>
									</select>

								</div>
							</div>
							
						</fieldset>
					</div>

					 
				</div>

				<div class="row text-center">
					<div class="row">
<!-- 						<div class="col-md-1"> -->

<!-- 							<span class="padding-left-10"> <a -->
<!-- 								class="btn btn-success btn-sm" -->
<!-- 								data-ng-click="helpVideo('Cargo_Arrival','Cargo Arrival Help')">Help -->
<!-- 									video</a> -->
<!-- 							</span> -->
<!-- 						</div> -->
						<div class="col-md-11 ">
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success" type="button" tooltip="Search"
									ng-click="view(tdrmlo)">
									<i  class="fa fa-eye" aria-hidden="true"></i> View
								</button>
							</security:authorize>
							<button type="button" class="btn btn-info" tooltip="Reset"
								ng-click="resetValue()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							<security:authorize access="hasRole('${form_code}_${view}')">
<!-- 								<button class="btn btn-success" type="button" tooltip="Send Mail JAL Loadings" -->
<!-- 									ng-click="SendMail(tdrmlo)"> -->
<!-- 									<i  class="icon-envelope green "></i> Send e-mail to DXB T/S Desk -->
<!-- 								</button> -->
							</security:authorize>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
