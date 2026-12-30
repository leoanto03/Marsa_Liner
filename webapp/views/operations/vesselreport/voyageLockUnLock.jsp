<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-list"
		st-table="displayedCollection" st-safe-src="rowCollection">
		<div class="wrapper-md">
			<div class="panel panel-default panel-default-form">
				<div class="panel-heading panel-heading-form font-bold"
					style="display: flex; align-items: center; justify-content: space-between; padding: 8px 15px; min-height: 40px;">
					<ol class="breadcrumb padding-left-0" style="margin-bottom: 0;">
						<li><a>Voyage Lock And Unlock</a></li>
					</ol>
					<div class="search-container" style="width: 220px;">
						<input type="text" st-search=""
							class="form-control input-sm bg-white rounded padder"
							placeholder="Search"
							style="width: 100%; height: 28px; font-size: 12px;">
					</div>
				</div>

				<div class="panel panel-default">

					<div class="panel-body float-left padding-0" style="width: -webkit-fill-available;">
						<div class="table-responsive ">
							<table
								class="table table-striped table-hover dataTable no-footer" style="border: groove;">
								<thead class="dataTables-Main-Head" style="border: ridge;">
									<tr>
										<th class="sorting width_10" style="text-align: center;" st-sort="week">Year</th>
										<th class="sorting width_10" style="text-align: center;" st-sort="year">Week</th>
										<th class="sorting width_10" style="text-align: center;" st-sort="voyageId">Voyage</th>
										<th class="sorting width_10"style="text-align: center;" st-sort="activityType">Activity</th>
										<th class="sorting width_10" style="text-align: center;" st-sort="lock">Action</th>
									</tr>
								</thead>
								<tbody class="dataTables-Main-Body" style="border: thick;">
									<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
										ng-repeat="objBean in displayedCollection">

										<td style="text-align: center;" st-sort="week">{{objBean.week}}</td>
										<td style="text-align: center;" st-sort="year">{{objBean.year}}</td>
										<td style="text-align: center;" st-sort="voyageId">{{objBean.voyageId}}</td>
										<td style="text-align: center;" st-sort="activityType">{{objBean.activityType}}</td>
										<td style="text-align: center; vertical-align: text-centre;" st-sort="lock">
											<security:authorize access="hasRole('F3833_${approve}')">
												<span data-toggle="tooltip" title="Voyage Lock" ng-if = "objBean.lock"
													class="text-right"><button class="btn btn-success" style="border-radius: 20%;"
													ng-click="updateStatus(objBean,'Lock')" type="button">
													<i class="fa fa-lock"></i> Lock </button>
												</span>
											</security:authorize> <security:authorize access="hasRole('F3833_${unlock}')">
												<span data-toggle="tooltip" title="Voyage Unlock" ng-if = "objBean.unlock"
													class="text-right"> <button class="btn btn-danger" style="background-color: mediumvioletred !important;color: black !important;border-radius: 20%;" 
													ng-click="updateStatus(objBean,'Unlock')" type="button">
													<i class="fa fa-unlock"></i> Un Lock </button>
												</span>
											</security:authorize>
										</td>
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
		</div>
	</div>
</div>