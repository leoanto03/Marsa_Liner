<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Module</label>
								<div class="col-md-7">
									<!-- <div id="quotationNo" class="selectivity-input example-input selectivity-slot vessel_sel"></div> -->
									<selectivity list="moduleList" property="changelog.module"
										id="sector_id" object="sector" ng-model="changelog.module"></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Date</label>
								<div class="col-md-7">

									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="date1from">
											<input type="text" class="form-control input-sm" name="date1"
												id="date1" ng-model="changelog.date1"
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</div>
					</div>
					</fieldset>

					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Release date</label>
								<div class="col-md-7">

									<div class="col-md-7 inputGroupContainer">
										<div class="input-group input-append date" id="releaseOn">
											<input type="text" class="form-control input-sm"
												name="release" id="release" ng-model="changelog.release"
												placeholder='dd/mm/yyyy' /> <span
												class="input-group-addon add-on"> <span
												class="glyphicon glyphicon-calendar"></span>
											</span>
										</div>
									</div>
								</div>
							</div>

						</fieldset>
					</div>
				</div>
		</div>
		<div class="row text-center">

			<div class="row">
				<div class="col-md-12 ">
					<%-- <security:authorize access="hasRole('${form_code}_${search}')"> --%>
					<button class="btn btn-success" type="submit" title="Search"
						ng-click="searchSearch(changelog)">
						<i class="fa fa-search"></i>
					</button>
					<%-- </security:authorize> --%>
					<button class="btn btn-info" type="button" title="Reset"
						ng-click="reset()">
						<i class="fa fa-undo"></i>
					</button>
					<%-- <security:authorize access="hasRole('${form_code}_${add}')"> --%>
					<button class="btn btn-primary" type="button" ng-click="add()"
						title="Add">
						<i class="fa fa-plus"></i>
					</button>
					<%-- </security:authorize> --%>
				</div>
			</div>
		</div>
		</form>
	</div>
</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-body" st-table="displayedCollection"
			st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table id="dt_basic"
					class="table table-striped table-bordered table-hover dataTable no-footer"
					width="100%" role="grid" aria-describedby="dt_basic_info">
					<thead class="dataTables-Main-Head">
						<tr role="row">
							<th class="sorting width_15" st-sort="refNo">CHANGE
								LOG NO.</th>
							<th class="sorting width_15" st-sort="moduleName">MODULE</th>
							<th class="sorting width_15" st-sort="date1">DATE</th>
							<th class="sorting width_15" st-sort="release">RELEASE DATE</th>
							<th class="sorting width_20" st-sort="description">DESCRIPTION</th>
							<th class="sorting width_15" st-sort="reference">REFERENCE</th>
							<th>Action</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objTranslationItem in displayedCollection">
							<td><!-- <span tooltip="{{objTranslationItem.refNo}}"
								class="tool-tip-span">{{objTranslationItem.refNo}}</span> -->  
								<a
								href="#/help/changeLog/view/{{objTranslationItem.refNo}}">
									<span tooltip="{{objTranslationItem.refNo}}"
									class="tool-tip-span">{{objTranslationItem.refNo}}</span>
								</a></td>


							<td><span tooltip="{{objTranslationItem.moduleName}}"
								class="tool-tip-span">{{objTranslationItem.moduleName}}</span></td>
							<td><span tooltip="{{objTranslationItem.date1}}"
								class="tool-tip-span">{{objTranslationItem.date1}}</span></td>
							<td><span tooltip="{{objTranslationItem.release}}"
								class="tool-tip-span">{{objTranslationItem.release}}</span></td>
								<td><span tooltip="{{objTranslationItem.description}}"
								class="tool-tip-span">{{objTranslationItem.description}}</span></td>
							<td><span tooltip="{{objTranslationItem.reference}}"
								class="tool-tip-span">{{objTranslationItem.reference}}</span></td>

							<td class="td-actions text-center"><span> <i
									class="fa  fa-pencil text-success text"
									data-ng-click="editRowBtn(objTranslationItem.refNo)"
									tooltip="Edit"></i>
							</span> <span> <i class="fa fa-trash-o text-danger-dker text"
									data-ng-click="deleteRow(objTranslationItem.refNo,$index)"
									tooltip="Delete"></i>
							</span></td>
						</tr>
					</tbody>
				</table>
			</div>
			<footer class="panel-footer">
				 <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
		</div>
	</div>
</div>
