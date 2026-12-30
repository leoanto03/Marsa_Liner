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
.legend-bg{
background: #eeece1;
}
</style>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<input type="hidden" value="${form_code}" id="form_code_id">
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
						       <label class="col-md-5 control-label">Fin Year</label>
						       <div class="col-md-7">
						       	 <select class="form-control input-sm" ng-model="insClaimsModelData.finYear" ng-options="yr.id as yr.text for yr in finYearList" name="FinYear"
						         friendly-name="FinYear" validation="required">
						          <option value="">Select</option>
						         </select>
						        <!-- <input type="text" class="form-control input-sm" name="FinYear" ng-model="insClaimsModelData.finYear" ng-disabled="true" /> -->
						       </div>
						     </div>
						</fieldset>
					</div>

					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
						       <label class="col-md-5 control-label">Club</label>
						       <div class="col-md-7">
						       	<select class="form-control input-sm" ng-model="insClaimsModelData.clubCode" ng-options="club.clubCode as club.clubName for club in clubList" name="Club Name"
						         friendly-name="Club Name" validation="required">
						        	<option value="">Select</option> 
						        </select>
						       </div>
						     </div>
						</fieldset>
					</div>
				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-12 col-lg-12">
							<fieldset>
								<div ng-if="claimHeaderList.length > 0" class="padding-top-20">
										<header id="btntoggle" data-role="heading"
											class="btn btn-default col-sm-12 col-md-12 col-lg-12"
											data-ng-click="isCollapsed = !isCollapsed">
											<div class="row">
												<a>Report Header</a>
											</div>
										</header>
										<div data-role="content" class="form-horizontal border-color"
											data-collapse="isCollapsed">
											<ul class="dragList row list-unstyled">
												<li class="col-md-3 col-sm-3 col-lg-3">
													<div class="row width_100">
														<label class="control-label col-md-9">SELECT ALL :</label>
														<div class="col-md-3">
															<label class="i-checks m-b-none checkbox"> <input
																type="checkbox" data-ng-click="selectAll(selectall)"
																data-ng-model="selectall" /><i></i>
															</label>
														</div>
													</div>
												</li>
												<li data-ng-repeat="column in claimHeaderList"
													class="col-sm-3 col-md-3 col-lg-3">
													<div class="row width_100" data-ng-drag="column.isDraggable"
														data-ng-drop="column.isDraggable"
														data-ng-drop-success="onDropComplete($index, $data,$event)"
														data-ng-drag-data="column">
														<label class="control-label col-md-9">{{column.title}} :</label>
														<div class="col-md-3">
															<label class="i-checks m-b-none checkbox"> <input
																type="checkbox"
																data-ng-click="getSelectedColumn(column)"
																data-ng-model="column.visible"
																data-ng-disabled="column.isDefault" /> <i></i>
															</label>
														</div>
													</div>
												</li>
												<li class="col-md-3 col-sm-3 col-lg-3 last-child"
													data-ng-drop="true"
													data-ng-drop-success="onDropComplete($index, $data,$event)">
													<div class="row">
														<div class="col-md-4">
															<label class="i-checks m-b-none checkbox"> </label>
														</div>
													</div>
												</li>
											</ul>
										</div>

								</div>
							</fieldset>
						
					</div> <!-- /col-sm-12 -->
				</div> <!-- /row -->
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">
							<security:authorize access="hasRole('${form_code}_${view}')">
								<button class="btn btn-success" data-ng-click="viewReport('claimReport')">
									<i class="fa fa-search"> </i>View Report
								</button>
							</security:authorize>							
						</div>
						
							
							<div class="table-responsive col-sm-12 col-md-12 col-lg-12 m-t-sm"
								data-ng-if="claimHeaderList.length > 0 && rowCollection.length>0"
								st-table="displayedCollection" st-safe-src="rowCollection">
								<fieldset class="width_100">
								<legend  class="width_50 b-a m-b-none legend-bg" ng-bind="insClaimsModelData.finYear"></legend>
								<table  class="table table-striped b-t b-light table-hover dataTable no-footer">
									<thead class="dataTables-Main-Head">
										<tr>											
											<th class="width_12 text-center"
												data-ng-repeat="column in claimHeaderList"
												data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
										</tr>
	
									</thead>
									<tbody>
										<tr data-ng-repeat="reportObj in displayedCollection">										
											<td class="width_12 padding-number-align text-center"
												data-ng-repeat="column in claimHeaderList"
												data-ng-class={hide:(!column.visible)}><span>{{reportObj[column.id]}}</span>
											</td>
										</tr>
									</tbody>
								</table>
								<footer class="panel-footer">
								 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
								</footer>
								</fieldset>
							</div> <!-- /table-respensive -->
						
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
