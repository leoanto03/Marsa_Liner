<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<%--  <div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%> --%>
			<ol class="breadcrumb padding-left-0">
				<li><a>Sales</a></li>
				<li><a>Trade</a></li>
				<li>Average Rate</li>
			</ol>
		</div>
		<div class="panel-body">
			<form class="form-horizontal" ng-submit="search(avgrate)">
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">SECTOR</label>
								<div class="col-md-7">
									<selectivity list="sectorList" property="avgrate.sector"
										id="sector_id" ng-model="avgrate.sector" name="sector_id"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">POL ISO CODE</label>
								<div class="col-md-7">
									<selectivity list="portisocodelist"
										property="avgrate.polisocode" id=polisocode_id
										" ng-model="avgrate.polisocode" name="polisocode_id"></selectivity>

								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control " name="validFrom"
											id="validFrom" ng-model="avgrate.validFrom"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POL</label>
								<div class="col-md-7">
									<selectivity list="port" property="avgrate.pol" id="pol_id"
										ng-model="avgrate.pol" name="pol_id"></selectivity>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">POD ISO CODE</label>
								<div class="col-md-7">
									<selectivity list="portisocodelist"
										property="avgrate.podisocode" id=podisocode_id
										" ng-model="avgrate.podisocode" name="podisocode_id"></selectivity>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control " name="validTo"
											id="validTo" ng-model="avgrate.validTo"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">POD</label>
								<div class="col-md-7">
									<selectivity list="port" property="avgrate.pod" id=pod_id
										" ng-model="avgrate.pod" name="pod_id"></selectivity>
								</div>
							</div>
							

						</fieldset>
					</div>
				</div>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12 ">

							<security:authorize access="hasRole('${form_code}_${search}')">
								<button class="btn btn-success" type="submit" tooltip="Search">
									<i class="fa fa-search"></i> Search
								</button>
							</security:authorize>

							<button class="btn btn-info" type="button"
								class="btn btn-success" tooltip="Reset" ng-click="resetData()">
								<i class="fa fa-undo"></i> Reset
							</button>

							<button class="btn btn-primary" type="button"
								class="btn btn-success" ng-click="exportData(avgrate)">
								<i class="fa fa-export"></i> Export Excel
							</button>

							<div class="excel"></div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb padding-left-0">
				<li><a>Average Rate</a></li>
			</ol>
		</div>
		<div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
			<div class="table-responsive ">
				<table
					class="table table-striped b-t b-light table-hover dataTable no-footer">
					<thead class="dataTables-Main-Head">
						<tr>
							<th class="width_7 text-center" st-sort="" >Sector</th>
							<th class="width_7 text-center" st-sort=""  >Pol</th>
							<th class="width_7 text-center" st-sort=""  >Pod</th>
							<th class="width_7 text-center" st-sort="" >Teus</th>
							<th class="width_7 text-center" st-sort=""  >OF REVENUE</th>
							<th class="width_7 text-center" st-sort="" >TOTAL REVENUE</th>
							<th class="width_7 text-center" st-sort="" >CN</th>
							<th class="width_7 text-center" st-sort=""  >DN</th>
							<th class="width_7 text-center" st-sort=""  >PER TEU OF</th>
							<th class="width_7 text-center" st-sort=""  >PER TEU REVENUE ( AFTER CN AND DN )</th>
						</tr>
					</thead>
					<tbody class="dataTables-Main-Body">
						<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'"
							ng-repeat="objavgrate in displayedCollection">
							<td class="width_7" ><span tooltip="{{objavgrate.sector}}" class="tool-tip-span text-wrap" ng-bind="objavgrate.sector"></span></td>
							<td class="width_7"><span tooltip="{{objavgrate.pol}}" 	class="tool-tip-span text-wrap"	ng-bind="objavgrate.pol"></span></td>
							<td class="width_7"><span tooltip="{{objavgrate.pod}}"	class="tool-tip-span text-wrap"	ng-bind="objavgrate.pod"></span></td>
							<td class="width_7  text-right"	ng-bind="objavgrate.teus"></td>
							<td class="width_7  text-right"	ng-bind="objavgrate.ofrev"></td>
							<td class="width_7  text-right" ng-bind="objavgrate.totalrev"></td>
							<td class="width_7  text-right"	ng-bind="objavgrate.cn"></td>
							<td class="width_7  text-right"	ng-bind="objavgrate.dn"></td>
							<td class="width_7  text-right" ng-bind="objavgrate.perteuof"></td>
							<td class="width_7  text-right"	ng-bind="objavgrate.perteurev"></td>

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

<%-- <%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 	<div class="panel panel-default panel-default-list"  st-table="displayedCollection" st-safe-src="rowCollection">
  		<%@include file="/views/layout/panel-header.jsp"%>
			<div class="panel-body float-left padding-0">
				<div class="table-responsive ">
 					<table class="table table-striped table-hover dataTable no-footer">
						 <thead class="dataTables-Main-Head">
	         				 <tr>
		            			 <th class="width_05">
			            			 <label class="i-checks m-b-none">
			            			 	<input type="checkbox" name="post[]" ><i></i>
			           				 </label>
		       					 </th>
		                 		 <th class="sorting width_05" st-sort="pol" ng-show="true">POL</th>
		           				 <th class="sorting width_05" st-sort="pod" ng-show="true">POD</th>
		          				 <th class="sorting width_3" st-sort="validfromDate" ng-show="true">Valid From</th>
		          				 <th class="sorting width_3" st-sort="validtillDate" ng-show="true">Valid To</th>
		       	  				 <th class="sorting width_05" st-sort="m20" ng-show="true">M20</th>
		       	 				 <th class="sorting width_05" st-sort="m40" ng-show="true">M40</th>
		       	 				 <th class="sorting width_05" st-sort="d20" ng-show="true">D20 </th>
		       	  				 <th class="sorting width_05" st-sort="d40" ng-show="true">D40</th>
		       	 			     <th class="sorting width_05" st-sort="r20" ng-show="true">R20</th>
		       	 				 <th class="sorting width_5" st-sort="r40" ng-show="true">R40</th>
		       	  				 <th class="sorting width_5" st-sort="avgratecode" ng-show="true">Average Code</th>
		           				 <th class="width_05">Action</th>
	                        </tr>
                         </thead>
                         <tbody class="dataTables-Main-Body">
 							<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="AverageRateCollections in displayedCollection"  >
          						 <td class="width_1">
        							<label class="i-checks m-b-none">
         							<input type="checkbox" name="post[]"  >
         							<i></i>
       							    </label>
       							 </td>
           						 <td ng-show="true">{{AverageRateCollections.pol}}</td>
           						 <td ng-show="true">{{AverageRateCollections.pod}}</td>
          						 <td ng-show="true">{{AverageRateCollections.validfromDate}}</td>
           						 <td ng-show="true">{{AverageRateCollections.validtillDate}}</td>
           						 <td ng-show="true">{{AverageRateCollections.m20}}</td>
           						 <td ng-show="true">{{AverageRateCollections.m40}}</td>
           						 <td ng-show="true">{{AverageRateCollections.d20}}</td>
           						 <td ng-show="true">{{AverageRateCollections.d40}}</td>
           						 <td ng-show="true">{{AverageRateCollections.r20}}</td>
           						 <td ng-show="true">{{AverageRateCollections.r40}}</td>
          						 <td ng-show="true">{{AverageRateCollections.avgratecode}}</td>          
          					     <td class="width_05 td-actions text-center">
                                      <security:authorize access="hasRole('${form_code}_${modify}')">
	                 				 <span>
	              						<i class="fa  fa-pencil text-success text" data-ng-click="editedRow(AverageRateCollections.avgratecode,$index)"></i>
	             					 </span>
                                     </security:authorize>
                                      <security:authorize access="hasRole('${form_code}_${delete}')">
	             					 <span>
	              						<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(AverageRateCollections.avgratecode,$index)"></i>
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
</div> --%>




