<div class="bg-light lter b-b wrapper-md">
	<div class="row">
		<div class="col-sm-12 col-xs-12 col-md-12">
		<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<!-- <ol class="breadcrumb padding-left-0">
				<li><a>Reports</a></li>
				<li><a x-ui-sref="app.reports.csr">CAT A B C SHARE : NHS-JAL & MUN-JAL</a></li>
			</ol> -->
		</div>
	</div>
</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default">
		<section widget-grid id="widget-grid" style="padding-top: 15px;">
			<div class="row" align="center">
				<div class="col-md-12">
					<div class="panel panel-default" st-table="displayedCollection"
						st-safe-src="rowCollection">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr> 
										<th class="width_10">YEAR</th>
										<th class="width_10">TOTAL CAT A</th>
										<th class="width_10">TOTAL CAT B</th>
										<th class="width_10">TOTAL CAT C</th>
										<th class="width_10">TOTAL JV</th>
										<th class="width_10">SHARE OF A</th>
										<th class="width_10">SHARE OF B</th>
										<th class="width_10">SHARE OF C</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body transasiaVol">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="ssfShareObj in dataCollection">
										<!-- <th class="width_10">{{ssfShareObj.sector}}</th>
										<td class="width_10">{{ssfShareObj.firstYear}}</td>
										<td class="width_10">{{ssfShareObj.secYear}}</td>
										<td class="width_10">{{ssfShareObj.thirdYear}}</td>
										<td class="width_10">{{ssfShareObj.fourthYear}}</td>
										<td class="width_10">{{ssfShareObj.fifthYear}}</td>
										<td class="width_10">{{ssfShareObj.sixthYear}}</td> -->
									</tr>
								</tbody>
							</table>
						</div>
					</div>
				</div>
			</div>
		</section>
	</div>
</div>