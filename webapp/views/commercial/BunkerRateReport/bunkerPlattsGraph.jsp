<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<style>
.border-color {
	border-width: thin;
	border-bottom-style: solid;
	border-left-style: solid;
	border-right-style: solid;
	border-left-color: rgb(209, 208, 208);
	border-right-color: rgb(209, 208, 208);
	border-bottom-color: rgb(209, 208, 208);
}

#container {
	max-width: 800px;
	height: 400px;
	margin: 1em auto;
}
#containerBunkerWise {
	max-width: 800px;
	height: 400px;
	margin: 1em auto;
}
#containerYearly {
	height: 400px;
	margin: 1em auto;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel panel-default panel-default-list">
			<%@include file="/views/layout/panel-header-form.jsp"%>
		</div>



		<div class="panel-body">
			<form name="salesReportForm" class="form-horizontal" novalidate>
				<ul class="nav nav-tabs" role="tablist">
					<li><a style="background-color: #FE2E64;"
						ng-click="SetIFrame('foQty')">Bunker Platts</a></li>				
					

				</ul>
				<div class="tab-content">
					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'foQty'">
						<div class="page-header">
							<h4 class="text-center">
								<b>Three Weeks Day Wise Port Graph</b>
							</h4>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-2 col-lg-2"></div>	
							<div class="col-sm-12 col-md-8 col-lg-8">	
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="dayWeekList" property="bunkerReport.dayWeekId "></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="bunkerTypes" property="bunkerReport.bunkerType "></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							</div>
							<div class="col-sm-12 col-md-2 col-lg-2"></div>		
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3"></div>
							<div class="col-sm-12 col-md-6 col-lg-6">
								<div id="container"></div>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3"></div>
						</div>
					</div>
				</div>	
				
				
				<div class="tab-content">
					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'foQty'">
						<div class="page-header">
							<h4 class="text-center">
								<b>Three Weeks Day Wise Bunker Type Graph</b>
							</h4>
						</div>
						<div class="row book-widget-row">	
							<div class="col-sm-12 col-md-2 col-lg-2"></div>					
							<div class="col-sm-12 col-md-8 col-lg-8">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="dayWeekList" property="bunkerReport.dayWeekIdBunkerWise"></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="portList" property="bunkerReport.port"></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							</div>
							<div class="col-sm-12 col-md-2 col-lg-2"></div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-3 col-lg-3"></div>
							<div class="col-sm-12 col-md-6 col-lg-6">
								<div id="containerBunkerWise"></div>
							</div>
							<div class="col-sm-12 col-md-3 col-lg-3"></div>
						</div>
					</div>
				</div>	
			<div class="tab-content">
					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'foQty'">
						<div class="page-header">
							<h4 class="text-center">
								<b>Yearly Bunker Type Wise Graph</b>
							</h4>
						</div>
						<div class="row book-widget-row">	
							<div class="col-sm-12 col-md-2 col-lg-2"></div>					
							<div class="col-sm-12 col-md-8 col-lg-8">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="yearList" property="bunkerReport.year"></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="portList" property="bunkerReport.portYear"></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							</div>
							<div class="col-sm-12 col-md-2 col-lg-2"></div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="containerYearly"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>
				</div>	
				
			<div class="tab-content">
					<div role="tabpanel" class="{{tabclass}}" ng-show="tab == 'foQty'">
						<div class="page-header">
							<h4 class="text-center">
								<b>Yearly Port Wise Graph</b>
							</h4>
						</div>
						<div class="row book-widget-row">	
							<div class="col-sm-12 col-md-2 col-lg-2"></div>					
							<div class="col-sm-12 col-md-8 col-lg-8">
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="yearListPort" property="bunkerReport.yearPort"></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							<div class="col-sm-12 col-md-6 col-lg-6">
								<fieldset>
									<div class="form-group ">
										<div class="col-sm-10 col-md-10 col-lg-10">
											<div class="col-md-5"></div>
											<div class="col-md-5">
												<selectivity list="bunkerTypesPort" property="bunkerReport.bunkerTypePort"></selectivity>
											</div>
										</div>
									</div>
								</fieldset>
							</div>
							</div>
							<div class="col-sm-12 col-md-2 col-lg-2"></div>
						</div>
						<div class="row book-widget-row">
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
							<div class="col-sm-12 col-md-10 col-lg-10">
								<div id="containerPortYearly"></div>
							</div>
							<div class="col-sm-12 col-md-1 col-lg-1"></div>
						</div>
					</div>
				</div>	
			</form>
		</div>
	</div>
</div>



