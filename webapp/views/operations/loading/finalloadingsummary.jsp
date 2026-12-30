<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
.ngdialog-content{
width: 76% !important;
  bottom: 160px !important;
  margin: 0 auto !important;
}

</style>
<div class="wrapper-md" ng-init="getDropdownvalue()">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="">Loading</a>
				</li>
				<li><a
					x-ui-sref="app.operations.loading.finalloadingsummary">Final Loading Summary</a>
				</li>
			</ol>
		</div>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" name="finalloadingSummaryList">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">

						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Vessel</label>
									<div class="col-md-8">
										<selectivity list="vesselist" property="vessel" name="vessel"
											object="finalloadingSummarylist.vessel"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">POL</label>
									<div class="col-md-8">
									
									<select ng-model="finalloadingSummarylist.pol" multiple="multiple"
              							id="pol"  name="pol" ng-options="option for option in voyagePolList"
              						></select>
										<!-- <selectivity list="voyagePolList"
											property="finalloadingSummarylist.pol" name="pol"></selectivity> -->
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Slot A/c</label>
									<div class="col-md-8">
										<selectivity list="slotList"
											property="finalloadingSummarylist.slot" name="slot"></selectivity>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label">Sub Slot A/c</label>
									<div class="col-md-8">
										<selectivity list="subslotList"
											property="finalloadingSummarylist.subslot" name="subslot"></selectivity>
									</div>
								</div>								

								<div class="form-group">
									<label class="col-md-4 control-label">Customer</label>
									<div class="col-md-8">
										<!-- <div class="input-group"> -->
											<select ng-model="finalloadingSummarylist.mloshtname" multiple="multiple"
												id="mloshortname_id" name="mloshortname_id"
												ng-options="option.id as option.text for option in mloList"
												nextvalue=pol_id>
											</select>
										<!-- </div> -->
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">Service</label>
									<div class="col-md-8">
										<label class="control-label">{{finalloadingSummarylist.service}}</label>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Activity</label>
									<div class="col-md-8">
										<label class="control-label">{{finalloadingSummarylist.activity}}</label>
									</div>
								</div>
							</fieldset>
						</div>


						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label">Voyage</label>
									<div class="col-md-8">
										<selectivity list="voyageList"
											property="finalloadingSummarylist.voyage" name="voyage"
											object="voyage"></selectivity>
									</div>

								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">POD</label>
									<div class="col-md-8">
										<!-- <selectivity list="voyagePodList"
											property="finalloadingSummarylist.pod" name="pod"></selectivity> -->
											<select ng-model="finalloadingSummarylist.pod" multiple="multiple"
              							id="pod"  name="pod" ng-options="option for option in voyagePodList"
              						></select>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">FPOD</label>
									<div class="col-md-8">
										<!-- <div class="input-group"> -->

											<select ng-model="finalloadingSummarylist.fpod" multiple="multiple" id="fpod_id"
												name="fpod_id"
												ng-options="option.id as option.text for option in port"
												>
											</select>

										<!-- </div> -->
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-4 control-label">Stack</label>
									<div class="col-md-8">
										<selectivity list="stackList"
											property="finalloadingSummarylist.stack" name="stack"></selectivity>
									</div>
								</div>
								
								<!-- <div class="form-group">
									<div class="col-md-8">
										
									</div>
								</div> -->
								
								<div class="form-group" style="padding-top: 6%;">
									<label class="col-md-4 control-label">Vessel Operator</label>
									<div class="col-md-8">
										<label class="control-label">{{finalloadingSummarylist.vesselOperator}}</label>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label">Company Location</label>
									<div class="col-md-8">
										<label class="control-label">{{finalloadingSummarylist.companyLocation}}</label>
									</div>
								</div>
								
							</fieldset>
						</div>

					</div>
				</div>
				<div class="form-actions" >
					<div class="row">
						<div class="col-md-12">
						  <security:authorize access="hasRole('${form_code}_${view}')">
						<!-- 	<button class="btn btn-success" type="button" 
								style="background-color: #ec694a; border-color: #ec694a;"
								data-ng-click="doSubmit(finalloadingSummarylist,'submitView1')">
								<i class="fa">Submit</i>
							</button> -->
							 <button class="btn btn-success" type="button" data-ng-click="doSubmit(finalloadingSummarylist,'submitView1')">
								Submit
       						</button>
       						<button class="btn btn-success" type="button"		
								data-ng-click="doSubmit(finalloadingSummarylist,'submitView')">
								FLS With Slot Status
							</button>
							</security:authorize>
							 <security:authorize access="hasRole('${form_code}_${add}')">
							<button class="btn btn-primary" type="button"
								data-ng-click="doSubmit(finalloadingSummarylist,'containerMap')">
								Container Map
							</button>
							</security:authorize>
							<security:authorize access="hasRole('${form_code}_${add}')">
							<button class="btn btn-primary" type="button"
								data-ng-click="doSubmit(finalloadingSummarylist,'tscontainerMap')">
								Transhipment Container Map
							</button>
							</security:authorize>
                        <security:authorize access="hasRole('${form_code}_${add_update}')">
							<button class="btn btn-success" type="button"
								data-ng-click="doSubmit1(finalloadingSummarylist,'flsHistory')">
								View History
							</button>
							</security:authorize>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
	<div class="row">
		<div class="col-sm-12 col-md-12 col-lg-12">
			<span class ="padding-left-10">
		 		<a class="btn btn-success btn-sm" data-ng-click="helpVideo('Final_Loading_Summary','Final Loading Summary Help')"> Final Loading Summary Help </a>	         	
		    </span>
		   
	    </div>
	</div> 
</div>
<script type="text/ng-template" id="myModalContentl">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<label class="control-label padder-v padder fontSize16">{{errorName}}</label>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-warning" ng-click="closeErrorDialog()">Close</button>
</div>
</div>
</div>
</script>
