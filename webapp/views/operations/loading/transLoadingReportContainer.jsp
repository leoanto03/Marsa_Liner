<style>
.row {
	margin-bottom: 19px;
}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
  <ol class="breadcrumb in line-block padding-left-10">
    <li>
     <a>Operations</a>
    </li>
    <li>
   <a>Transhipment</a>
    </li>
    <li>
     <a>Transhipment Loading Container</a>
    </li>
   </ol>
  </div>
 </div>
 <div class="wrapper-md">
 <div class="panel-body">

  <form class="form-horizontal" name="transhipmentLoadingForm" role="form" novalidate>
  <div class="table-responsive ">
   <table class="table table-striped table-bordered table-hover dataTable no-footer">
    <tr ng-repeat-start="(trindex,loadingdata) in transhipdata">
      <th rowspan=2 >VESSEL</th>
     <th rowspan=2 >VOYAGE</th>
     <th rowspan=2 >MLO</th>
     <th rowspan=2 >POL</th>
     <th rowspan=2 >POD</th>
     <th rowspan=2 >M20</th>
     <th rowspan=2 >M40</th>
     <th rowspan=2 >M45</th>
     <th rowspan=2 >D20</th>
     <th rowspan=2 >D40</th>
     <th rowspan=2 >D45</th>
     <th rowspan=2 >R20</th>
     <th rowspan=2 >R40</th>
      <th rowspan=2 >OOG20</th>
     <th rowspan=2 >OOG40</th>
     <th rowspan=2 >RI20</th>
     <th rowspan=2 >RI40</th>
     <th rowspan=2 >DI20</th>
     <th rowspan=2 >DI40</th>
     <th rowspan=2 >MI20</th>
     <th rowspan=2 >MI40</th>
  <!--    <th rowspan=2 >DH40</th>
     <th rowspan=2 >MH40</th>
     <th rowspan=2 >RH40</th> -->
     <th colspan=3>Teus</th>
     <th rowspan=2 ></th>
    </tr>
    <tr>
    <th>20'S</th>
    <th>40'S</th>
    <th>Total</th>
    </tr>
    <tr>
    
     <td>{{loadingdata.vesselId}}</td>
     <td>{{loadingdata.voyageNo}}</td>
     <td>{{loadingdata.mloshort}}</td>
     <td>{{loadingdata.pol}}</td>
     <td>{{loadingdata.fpod}}</td>
     <td>{{loadingdata.m20}}</td>
     <td>{{loadingdata.m40}}</td>
     <td>{{loadingdata.m45}}</td>
     <td>{{loadingdata.d20}}</td>
     <td>{{loadingdata.d40}}</td>
     <td>{{loadingdata.d45}}</td>
     <td>{{loadingdata.r20}}</td>
     <td>{{loadingdata.r40}}</td>
     <td>{{loadingdata.oog20}}</td>
     <td>{{loadingdata.oog40}}</td>
     <td>{{loadingdata.ri20}}</td>
     <td>{{loadingdata.ri40}}</td>
     <td>{{loadingdata.di20}}</td>
     <td>{{loadingdata.di40}}</td>
     <td>{{loadingdata.mi20}}</td>
     <td>{{loadingdata.mi40}}</td>
    <!--  <td>{{loadingdata.dh40}}</td>
     <td>{{loadingdata.mh40}}</td>
     <td>{{loadingdata.rh40}}</td> -->
      <td>{{loadingdata.teus20}}</td>
     <td>{{loadingdata.teus40}}</td>
     <td>{{loadingdata.totalTues}}</td>
  
     <td>
      <button ng-click="opencontainer(trindex)" class="btn btn-info">CONTAINER</button>
     </td>
    </tr>
    <tr ng-show="addindex==trindex">
     <th><input type="checkbox"
								id="selectall" ng-model="loadingdata.selectAll" ng-click="checkAll(selectAll,trindex)" /></th>
     <th colspan=4>Container</th>
     <th colspan=4>Size</th>
     <th colspan=3>POL</th>
     <th colspan=3>POD</th>
     <th colspan=3>Stack</th>
     <th colspan=3>MLO</th>
    </tr>
    <tr ng-repeat="slot in loadingdata.slotList" ng-show="addindex==trindex">
     <td><input type="checkbox"
         id="selectall" ng-model="slot.select" ng-click="check(trindex)" /></td>
     <td colspan=4>{{slot.containerNo}}</td>
     <td colspan=4>{{slot.size}}</td>
     <td colspan=3>{{slot.pol}}</td>
     <td colspan=3>{{slot.pod}}</td>
     <td colspan=3>VERESK</td>
     <td colspan=3>{{slot.mloshort}}</td>
    </tr>
    <tr ng-repeat-end></tr>
   </table>
   </div>
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
          <button class="btn btn-success" type="button" ng-click="saveData()">
           <i class="fa fa-save"></i>
           Save
          </button>
           <button class="btn btn-danger" type="button" ng-click="cancel()">
            <i class="fa fa-close"></i>
           Cancel
          </button>
          
      
         </div>
        </div>
       </div>
  </form>
 </div>
 </div>
</div>
