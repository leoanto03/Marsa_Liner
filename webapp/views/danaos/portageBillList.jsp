<div class="wrapper-md">
<div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
<%@include file="/views/layout/panel-header.jsp"%>
  <div class="panel-body float-left padding-0">
  
    <div class="" style="border:0px solid red">
    <table class="table table-striped table-hover dataTable no-footer">
         <thead class="dataTables-Main-Head">
          <tr>
           <th class="sorting width_8" st-sort="lpoCode">LPO Code</th>
           <th class="sorting width_8" st-sort="lpoDate">LPO Date</th>
           <th class="sorting width_8" st-sort="migratedLpoDate">Portage Bill Date</th>
           <th class="sorting width_9" st-sort="documentNo">Document No</th>
           <th class="sorting width_8" st-sort="vesselName">Vessel</th>
           <th class="sorting width_9" st-sort="orderPort">Order Port</th>
           <th class="sorting width_12" st-sort="department">Department</th>
           <th class="sorting width_12" st-sort="supplier">Supplier</th>
           <th class="sorting width_8" st-sort="jvNo">JV No.</th>
           <th class="width_8" >Action</th>
          </tr>
         </thead>
         <tbody class="dataTables-Main-Body">
          <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="lDanaosToSimaMigrationBeanLPO in displayedCollection">
           <td>  <a href="#/portagebill/view/{{lDanaosToSimaMigrationBeanLPO.lpoCode}}/view">
         <span tooltip="{{lDanaosToSimaMigrationBeanLPO.lpoCode}}" class="tool-tip-span font-blue text-nowrap">{{lDanaosToSimaMigrationBeanLPO.lpoCode}}</span>
           </td>
           <td >{{lDanaosToSimaMigrationBeanLPO.lpoDate}}</td>
           <td >{{lDanaosToSimaMigrationBeanLPO.migratedLpoDate}}</td>
           
           <td>{{lDanaosToSimaMigrationBeanLPO.documentNo}}</td>
           <td>{{lDanaosToSimaMigrationBeanLPO.vesselName}}</td>
           <td>{{lDanaosToSimaMigrationBeanLPO.orderPort}}</td>
           <td>{{lDanaosToSimaMigrationBeanLPO.department}}</td>
           <td>{{lDanaosToSimaMigrationBeanLPO.supplier}}</td>
           <td> <span><a ng-click="printJournalVoucherDiv(lDanaosToSimaMigrationBeanLPO.jvNo)"> 
               <span tooltip="{{lDanaosToSimaMigrationBeanLPO.jvNo}}" class="tool-tip-span font-blue">{{lDanaosToSimaMigrationBeanLPO.jvNo}}</span>
               </a></span>
           </td>
           <td class="td-actions text-center ">
                  <security:authorize access="hasRole('${form_code}_${approve}')">
                  <span ng-if="lDanaosToSimaMigrationBeanLPO.status!='A'">
                    <i class="fa fa-check  text"    tooltip="Approve" data-ng-click="viewApprove(lDanaosToSimaMigrationBeanLPO.lpoCode)"></i>
                   </span>
                  </security:authorize>
           </td>
          </tr>
         </tbody>
        </table>
     <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
    </div>
  
  </div>
  </div>
  </div>