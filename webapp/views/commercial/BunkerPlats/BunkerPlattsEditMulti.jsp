<style type="text/css">
input[type=number]::-webkit-inner-spin-button, input[type=number]::-webkit-outer-spin-button
	{
	-webkit-appearance: none;
	margin: 0;
}
.textareath {
	resize: vertical;
	max-height: 124px;
}

.ngdialog-content {
	max-width: 75% !important;
	width: 35% !important;
	bottom: 60px !important;
	margin: 2 auto !important;
}
table {
  font-family: arial, sans-serif;
  border-collapse: collapse;
  width: 100%;
}

td, th {
  border: 1px solid #dddddd;
  text-align: left;
  padding: 8px;
}
th {
  background: #42a5f594;
}

tr:nth-child(even) {
  background-color: #dddddd;
}
.centerAlign {
  margin-left: auto;
  margin-right: auto;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
	</div>
	<div class="panel-body">
		<form class="form-horizontal" method="POST"
			name="ProformaDtlBeanForm" novalidate>
			<div  class="form-actions">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<button data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="port in portCode" class="btn btn-success" type="submit" style="margin-left: 25px; margin-bottom: 25px;"
							class="btn btn-success" ng-click="selectOneforEdit($index)">
							<i class="fa fa-open"></i>{{port}}
						</button>
					</div>				
				</div>

			</div>
			<div class="form-actions">
				<div class="row">
					<div class="col-md-12">
						<button class="btn btn-danger" type="reset"
							class="btn btn-success" ng-click="cancel()">
							<i class="fa fa-close"></i>Close
						</button>
					</div>
				</div>
			</div>
		</form>

	</div>
</div>

