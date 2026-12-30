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
									<selectivity list="vesselList" property="tdrReport.vessel" id="vessel"></selectivity>
							 
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-6 inputGroupContainer">
									<!-- <selectivity list="portList" property="tdrReport.port"	id="port_id"   ></selectivity> -->
									
									<select id=port_id multiple="multiple" name="port"
										ng-model="tdrReport.port"
										ng-options="option.text for option in portList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in portList"
											value="{{getPortOptionId(option)}}"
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
									<selectivity list="voyageList" property="tdrReport.voyage"	id="voyage"></selectivity>
									
								</div>
							</div>
							
 
						</fieldset>
					</div>
					
						<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
								

							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-6 inputGroupContainer">
									<!-- <selectivity list="polList" property="tdrReport.pol"	id="pol"    ></selectivity> -->
									
									
									<select id="txtPol" multiple="multiple" name="pol"
										ng-model="tdrReport.pol"
										ng-options="option.text for option in polList"
										data-dropdownmultiselect>
										<option data-ng-repeat="option in polList"
											value="{{getPolOptionId(option)}}"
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
						
						<div class="col-md-11 ">
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success" type="button" tooltip="Search"
									ng-click="view(tdrReport)">
									<i  class="fa fa-eye" aria-hidden="true"></i> View
								</button>
							</security:authorize>
							<button type="button" class="btn btn-info" tooltip="Reset"
								ng-click="resetValue()">
								<i class="fa fa-undo"></i> Reset
							</button>
							
							 <security:authorize access="hasRole('${form_code}_${view}')">
<!-- 								<button class="btn btn-success" type="button" tooltip="Send Mail JAL Loadings" -->
<!-- 									ng-click="SendMail(tdrReport)"> -->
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
