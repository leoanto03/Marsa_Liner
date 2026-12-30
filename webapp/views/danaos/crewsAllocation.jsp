<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
	<div class="table-responsive">
       <table class="table table-striped table-hover dataTable no-footer"  >
     	<thead class="dataTables-Main-Head">
   		  <tr>
	   		  <th class="width_3 sorting" ng-show="true" st-sort="vessel">Vessel</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="dateCrew3">Date</th>
	           <th class="width_3 sorting" ng-show="true" st-sort="period">Period/Year</th>
          </tr>
  		</thead>
  		<tbody class="dataTables-Main-Body">
	  		<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="crewAllocation in displayedCollection">
	  			<td>
	  			<a href="#/Danaos/crewAllocationView/{{crewAllocation.vesselCode}}/{{crewAllocation.period}}/{{crewAllocation.yearCrew}}/{{crewAllocation.vessel}}/{{crewAllocation.dateCrew}}">
		             <span tooltip="{{crewAllocation.vessel}}" class="tool-tip-span font-blue">{{crewAllocation.vessel}}</span>
		         </a>
		        </td>
		        <td>
		             <span class="tool-tip-span">{{crewAllocation.dateCrew}}</span>
		        </td>
		        <td>
		              <span class="tool-tip-span">{{crewAllocation.period}} / {{crewAllocation.yearCrew}}</span>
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
  	