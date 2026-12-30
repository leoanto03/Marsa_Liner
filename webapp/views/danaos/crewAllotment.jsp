<div class="wrapper-md">
 <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
  <%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
	<div class="table-responsive">
       <table class="table table-striped table-hover dataTable no-footer"  >
     	<thead class="dataTables-Main-Head">
   		  <tr>
	   		   <th class="width_30 sorting" ng-show="true" st-sort="vessel">Vessel</th>
	           <th class="width_25 sorting" ng-show="true" st-sort="dateCrew2">Crew Allot Date</th>
	           <th class="width_20 sorting" ng-show="true" st-sort="period">Period/Year</th>
            <th class="width_20 sorting" ng-show="true" st-sort="period">Approved Date</th>
              <th class="width_20 sorting" ng-show="true" st-sort="period">JV No.</th>
               <th class="width_30 sorting" ng-show="true" >Action</th>
          </tr>
  		</thead>
  		<tbody class="dataTables-Main-Body">
	  		<tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="crewAllotment in displayedCollection">
	  			<td class="width_25">
	  			<a href="#/Danaos/crewAllotmentView/{{crewAllotment.vesselCode}}/{{crewAllotment.period}}/{{crewAllotment.yearCrew}}/{{crewAllotment.vessel}}/{{crewAllotment.dateCrew}}/view/{{crewAllotment.crewAllocDate}}">
		             <span tooltip="{{crewAllotment.vessel}}" class="tool-tip-span font-blue">{{crewAllotment.vessel}}</span>
		         </a>
		        </td>
		        <td class="width_20">
		             <span class="tool-tip-span">{{crewAllotment.dateCrew}}</span>
		        </td>
		        <td class="width_15">
		              <span class="tool-tip-span">{{crewAllotment.period}} / {{crewAllotment.yearCrew}}</span>
		        </td>
           <td class="width_20">
               <span class="tool-tip-span">{{crewAllotment.crewAllocDate}}</span>
          </td>
                <td class="width_20">
           	     <span><a ng-click="printJournalVoucherDiv(crewAllotment.jvNo)"> 
               <span tooltip="{{crewAllotment.jvNo}}" class="tool-tip-span font-blue">{{crewAllotment.jvNo}}</span>
               </a></span>
          	     
                </td >
                <td class="width_25 td-actions text-center ">
                  <security:authorize access="hasRole('${form_code}_${approve}')">
                  <span ng-if="crewAllotment.status!='A'">
                    <i class="fa fa-check  text" data-ng-click="viewApprove(crewAllotment)"></i>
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
  	