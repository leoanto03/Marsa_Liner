<%@taglib uri="http://www.springframework.org/tags" prefix="spring"%>
<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div id="content">
 <!-- widget grid -->
 <section data-widget-grid id="widget-grid">
  <div class="row">
   <article class="col-sm-12">
    <div data-jarvis-widget id="standard-datatable-widget">
     <header>
      <span class="widget-icon">
       <i class="fa fa-table"></i>
      </span>
       <span><state-breadcrumbs></state-breadcrumbs>  </span>
       <div class="widget-toolbar">
            <!-- add: non-hidden - to disable auto hide -->
            <div>
				<span>
					<span class="button-icon" data-reset-widgets rel="tooltip" title="<spring:message code="title.widget.reset"></spring:message>"
                          data-placement="bottom"
                          >
						<i class="fa fa-refresh"></i>
					</span>
				</span>
            </div>
        </div>
     </header>
     <div role="content">
      <div class="widget-body no-padding">
       <div
        class="dataTables_wrapper form-inline dt-bootstrap no-footer ui-jqgrid ui-corner-all"
        data-st-table="displayedCollection"
        data-st-safe-src="rowCollection">
        <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" role="grid" aria-describedby="dt_basic_info">
	         <thead class="dataTables-Main-Head">
				<tr>
					<th class="width_1 table-heading"><label class="i-checks m-b-none">
		             <input type="checkbox">
		             <i></i>
		            </label></th>
						<th class="sorting width_10" data-st-sort=""> Unit Of Measure </th>
						<th class="sorting width_20" data-st-sort=""> Description </th>
						<th class="sorting width_8" st-sort=""> Round Precision </th>
						<th class="sorting width_3" st-sort=""> Active </th>
						<th class="width_8 text-center table-heading"><spring:message code="label.action"></spring:message></th>
				</tr>
			 </thead>
	         <tbody class="dataTables-Main-Body">
	          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="manageUoM in displayedCollection">
	          <td data-cs-select="manageUoM"></td>
				<td>{{manageUoM.uomName}}</td>
				<td>{{manageUoM.uomDescription}}</td>
				<td>{{manageUoM.roundPrecision}}</td>
				<td align="center">
					<input type="checkbox" checked="checked" disabled="disabled" ng-model ="manageUoM.isPositive">
				</td>
	          <td class=" td-actions text-center">
	            <security:authorize access="hasRole('${form_code}_${modify}')">
				<span>
					<i class="fa  fa-pencil text-success text" data-ng-click="editRow(manageUoM)"></i>
				</span>
				</security:authorize>
				  <security:authorize access="hasRole('${form_code}_${delete}')">
				<span>
					<i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(manageUoM)"></i>
				</span>
				</security:authorize>
				</td>
	          </tr>
	         </tbody>
	        </table>
        <div class="dt-toolbar-footer"
         data-smart-include="views/layout/toolbar-footer.tpl"></div>
       </div>
      </div>

     </div>
     <!-- end widget div -->
    </div>
    <!-- end widget -->
   </article>
   <!-- WIDGET END -->
  </div>
 </section>
</div>