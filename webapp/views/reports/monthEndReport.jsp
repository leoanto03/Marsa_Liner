<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<!-- <script type="text/javascript"
	src="/js/vendor/angular-chart/grouped-categories.js"> -->
    
</script>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal" novalidate name="arform">
			<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
				<div class="form-group">
					<label class="col-md-6 control-label  vessel-text">Year </label>
					<div class="col-md-6">
<!-- 						<selectivity list="yearList" property="report.year" id="yearId"></selectivity> -->
						<select ng-model="report.year" multiple="multiple" id="yearId" name="yearName"
							ng-options="option.id as option.text for option in yearList">
						</select>
					</div>
				</div>
				</fieldset>
				</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
				<div class="form-group">
					<label class="col-md-6 control-label  vessel-text">Month </label>
					<div class="col-md-6">
						<select ng-model="report.month" multiple="multiple" id="month" name="month"
							ng-options="option.id as option.text for option in monthList">
						</select>
					</div>
				</div>
				</fieldset>
				</div>
							<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
				<div class="form-group">
					<label class="col-md-6 control-label  vessel-text">Vessel</label>
					<div class="col-md-6">
						<select ng-model="report.vessel" multiple="multiple" id="vessel" name="vessel"
							ng-options="option.id as option.text for option in vesselList">
						</select>
					</div>
				</div>
				</fieldset>
				</div>
				</form>
		</div>
		</div>
		</div>
	
					<div class="col-md-12">
		
		<button type="button" class="btn btn-info" data-toggle="collapse" data-target="#demo" aria-expanded="true" style="width: 100%; background-color: #42a5f5 !important;">Graph - I<!-- <i class="fa fa-chevron-down" aria-hidden="true" style="margin-left: 98%;"></i> --></button>
		  </div>
		  <div id="demo" class="collapse">
			
					<div id="container" style="width:100% !important"></div>
					
				
     
			
		<div class="panel-body float-left padding-0" ng-if="chartHeaderData.length > 0"
			style="overflow-x: auto; overflow-x: scroll; width: 100%;">
			
			<div class="table-responsive "  >
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th rowspan="2">MON/Vessel</th>
							<th class="text-center" ng-repeat="hdr in chartHeaderData track by $index" colspan="3">{{hdr.name}}</th>
						</tr>
						<tr>
							<th ng-repeat="hdr in hdrList track by $index">{{hdr}}</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="rowData in chartData track by $index">
								<td>{{rowData.name}}</td>
								<td ng-repeat="data in rowData.data track by $index">{{data}}</td>
							</tr>
							</tbody>
				</table>
			</div>
		</div>
		</div>
		
		<div class="panel-body">
			<form class="form-horizontal" novalidate name="arform">
		  </form>
				</div>
								<div class="col-md-12">
		<button type="button" class="btn btn-info" data-toggle="collapse" data-target="#demo1" aria-expanded="true" style="width: 100%; background-color: #42a5f5 !important;">Graph - II<!-- <i class="fa fa-chevron-down" aria-hidden="true" style="margin-left: 98%;"></i> --></button>
		  </div>
					  <div id="demo1" class="collapse">
					<div id="container1" style="width:100% !important"></div>
				
			<div class="panel-body float-left padding-0" ng-if="chartHeaderData1.length > 0"
			style="overflow-x: auto; overflow-x: scroll; width: 101%;">
			<div class="table-responsive ">
				<table class="table table-striped table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th rowspan="2">MON/Vessel</th>
							<th class="text-center" ng-repeat="hdr in chartHeaderData1 track by $index" colspan="2">{{hdr.name}}</th>
						</tr>
						<tr>
							<th ng-repeat="hdr in hdrList1 track by $index">{{hdr}}</th>
						</tr>
					</thead> 
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="rowData in chartData1 track by $index">
								<td>{{rowData.name}}</td>
								<td ng-repeat="data in rowData.data track by $index">{{data}}</td>
							</tr>
							</tbody>
				</table>
			</div>
		</div>
		</div>
		