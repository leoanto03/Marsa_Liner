</style>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md" ><!-- ng-init="getDropdownvalue()"-->
	<div class="panel panel-default panel-default-form">
	
		<!-- <div class="panel-heading panel-heading-form font-bold"> -->
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb inline-block padding-left-10">
				<li><a>Operation</a></li>
				<li><a x-ui-sref="">Vessel Report</a></li>
				<li><a x-ui-sref="">Discharge Summary</a></li>
			</ol> -->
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
										<selectivity list="voyagePolList"
											property="finalloadingSummarylist.pol" name="pol"></selectivity>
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
									<label class="col-md-4 control-label">Service</label>
									<div class="col-md-8">
										<label class="control-label">{{finalloadingSummarylist.service}}</label>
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
										<selectivity list="voyagePodList"
											property="finalloadingSummarylist.pod" name="pod"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Company Location</label>
									<div class="col-md-8">
										<label class="control-label">{{finalloadingSummarylist.companyLocation}}</label>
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

					</div>
				</div>
				<div class="form-actions" >
					<div class="row">
						<div class="col-md-12">
						<security:authorize access="hasRole('${form_code}_${add}')">
							<button class="btn btn-success" type="button" 	tooltip="Search"							
								data-ng-click="doSubmit(finalloadingSummarylist,'submitView')">
								<i class="fa">Submit</i>
							</button>
							 <!-- <button class="btn btn-success" type="submit" tooltip="Search" ng-click="submit()"> Submit -->
       						</button>
						</security:authorize>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<script type="text/ng-template" id="myModalContentl1">
<div class="modal-header"></div>
<div class="row">
<div class="col-lg-12">
		<div class="form-group">
<label class="control-label padder-v padder fontSize16">{{errorName}}</label>
		</div>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-warning" ng-click="closeErrorDialog1()">Close</button>
</div>
</div>
</div>
</script>