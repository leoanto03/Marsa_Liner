<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
        <form class="form-horizontal" name="userwiseform" novalidate method="post">
         <header></header>
         <fieldset>
          <div class="form-group col-xs-12 " id="inputField">
      <label for="inputPassword" class="col-xs-4">Employee Name<span style="color: red;">*</span></label>
      <div class="col-md-4">
        <selectivity list="employeeList" property="userwisesector.employee" id="employee" ng-model="userwisesector.employee"
               name="employee" form-name="userwiseform"
               validation="required" friendly-name="Employee Name"></selectivity>
      </div>
     </div>
          <div class="row">
           <div class="col-sm-12 col-md-12 col-lg-12">
            <div class="content well">
             <div ng-repeat="(tIndex, table) in userwisesector.tables">
              <div class="row padding-top-15">
               <div class="col-md-12">
                <table class="table table-bordered">
                 <tr>
                  <th class="sorting width_10" >SELECT</th>
                  <th class="sorting width_10" >S.No</th>
                  <th class="sorting width_30" >Sector<span style="color: red;">*</span></th>
                  <th class="sorting width_30" >Port<span style="color: red;">*</span></th>
                 </tr>
                 <tbody ng-repeat="(trIndex, row) in table.row">
                  <tr>
                  
                    <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.section[$index]"><i></i></label></td>
                
                   <td>
                    <label for="serialNo" class="control-label col-xs-4">{{trIndex+1}}</label>
                   </td>
                   <!--  <td><input type="text" name="employee" ng-model="employee"></td> -->
                   <td>
                   <!--  <select class="form-control" name="sector" ng-model="row.sector" ng-options="r.sectorId as r.sectorName for r in sectorList" required="true">
                     <option value="" selected="selected">--Select--</option>
                    </select> -->
                     <selectivity list="sectorList" property="row.sector" id="sector{{trIndex+1}}" ng-model="row.sector"  
                 name="{{ 'sector' + trIndex }}"
                    form-name="userwiseform"
                    validation="required"
                    friendly-name="{{ 'Row' + (trIndex+1) + '(Sector)'}}"></selectivity>
                   </td>
                   <td id="focusPort">
                    <ui-select multiple ng-model="row.mulPort" theme="select2" ng-disabled="disabled" name="mulPort"
                     style="width: 300px;" validation="required" form-name="userwiseform"
                    friendly-name="{{ 'Row' + (trIndex+1) + 'Port'}}" > <ui-select-match placeholder="Select...">{{$item.portName}}</ui-select-match>
                    <ui-select-choices repeat="r.portId as r in portList">{{r.portId}}</ui-select-choices> </ui-select>
                   </td>
                  </tr>
                 </tbody>
                </table>
                <button ng-click="addRow(table)" class="btn btn-primary" ng-disabled="userForm{{$index}}.$invalid" type="button">
                 <i class="fa fa-plus"></i>
                </button>
                <button ng-click="removeRow(table)" class="btn btn-danger" ng-disabled="userForm{{$index}}.$invalid" type="button">
                 <i class="fa fa-trash-o"></i>
                </button>
               </div>
              </div>
             </div>
             <br>
             <div class="form-actions">
              <div class="row">
               <div class="col-md-12">
                <button class="btn btn-success" type="button" ng-click="save(userwiseform,userwisesector)">
                 <i class="fa fa-save"></i>
                 Save
                </button>
                <button class="btn btn-danger" ng-click="cancel()" type="button">
                 <i class="fa fa-close"></i>
                 Cancel
                </button>
               </div>
              </div>
             </div>
            </div>
           </div>
          </div>
         </fieldset>
        </form>
       </div>
       <!-- end widget content -->
      </div>
      </div>
      
   