
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
		<%-- <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb inline-block padding-left-10">
				<li><a>MIS</a></li>
				<li><a>Management</a></li>
				<li><a>Activities</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<div class="page-header">
				<h4 class="text-center">
					<b>CAPTURE TEAM ACTIVITIES</b>
				</h4>
			</div>
			<form name="salesReportForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">BOC'S CODE</label>
								<div class="col-md-7">

									<selectivity list="bocdataList" property="bocCodepro"
										id="bocCodepro_id" name="bocCodepro_id" ng-model="bocCodepro"
										validation="required" friendly-name="BOC'S CODE"
										form-name="salesReportForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">YEAR</label>
								<div class="col-md-7">

									<selectivity list="lastyearList" property="year"
										id="year_id" name="year_id" ng-model="year"
										  friendly-name="YEAR"
										form-name="salesReportForm"></selectivity>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">SECTOR</label>
								<div class="col-md-7">

									<selectivity list="sectorList" property="sector"
										id="sector_id" name="sector_id" ng-model="sector"
										  friendly-name="SECTOR"
										form-name="salesReportForm"></selectivity>
								</div>
							</div>
							
							<div class="form-group ">
								<label class="col-md-5 control-label">GRAPH TYPE</label>
								<div class="col-md-7">

									<selectivity list="graphList" property="graphtype"
										id="graphtype_id" name="graphtype_id" ng-model="graphtype"
										  friendly-name="GRAPH TYPE" validation="required" 
										form-name="salesReportForm"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
								<button class="btn btn-success" type="button"
									ng-click="show(salesReportForm)">
									Show
								</button>
							</div>
				</div><br>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
					<div class="col-sm-12 col-md-10 col-lg-10">
						<div id="activityBocData" ></div>
					</div>
					<div class="col-sm-12 col-md-1 col-lg-1"></div>
				</div>
			</form>
		</div>
	</div>
</div>
