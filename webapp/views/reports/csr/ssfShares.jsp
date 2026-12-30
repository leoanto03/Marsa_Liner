<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<!-- <div class="panel-heading panel-heading-list padding-right-0 padding-left-0 float-left font-bold"> -->
		<%@include file="/views/layout/panel-header.jsp"%>
		<section widget-grid id="widget-grid" style="padding-top: 15px;">
			<div class="row">
				<div class="col-sm-12">
					<h3 class="text-center" data-ng-model="year">MARSALINER SHARES IN JV
					</h3>
				</div>
			</div>
			<div class="row" align="center">
				<div class="col-md-1"></div>
				<div class="col-md-10">
					<div class="panel panel-default" st-table="displayedCollection"
						st-safe-src="rowCollection">
						<div class="table-responsive ">
							<table
								class="table table-striped b-t b-light table-hover dataTable no-footer">
								<thead class="dataTables-Main-Head">
									<tr>
										<th class="width_10">SECTOR</th>
										<!-- <th class="width_10">2010</th><th class="width_10">2011</th><th class="width_10">2012</th><th class="width_10">2013</th><th class="width_10">2014</th><th class="width_10">2015</th> -->
										<th class="width_10"
											data-ng-class="$index % 2 == 0? 'even' : 'odd'"
											ng-repeat="year in ssfYear">{{year}}</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body transasiaVol">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="ssfShareObj in displayedCollection">
										<td class="width_10">{{ssfShareObj.sector}}</td>
										<td class="width_10">{{ssfShareObj.firstYear}}</td>
										<td class="width_10">{{ssfShareObj.secYear}}</td>
										<td class="width_10">{{ssfShareObj.thirdYear}}</td>
										<td class="width_10">{{ssfShareObj.fourthYear}}</td>
										<td class="width_10">{{ssfShareObj.fifthYear}}</td>
										<td class="width_10">{{ssfShareObj.sixthYear}}</td>
									</tr>
								</tbody>
							</table>
						</div>
						<footer class="panel-footer panel-footer-list">
							<%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
						</footer>
					</div>
				</div>
			</div>
		</section>
	</div>
</div>